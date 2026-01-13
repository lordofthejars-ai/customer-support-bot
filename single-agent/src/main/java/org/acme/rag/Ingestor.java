package org.acme.rag;


import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.DocumentSplitter;
import dev.langchain4j.data.document.loader.FileSystemDocumentLoader;
import dev.langchain4j.data.document.parser.TextDocumentParser;
import dev.langchain4j.data.document.splitter.DocumentSplitters;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.onnx.allminilml6v2.AllMiniLmL6V2EmbeddingModel;
import dev.langchain4j.model.openai.OpenAiChatModelName;
import dev.langchain4j.model.openai.OpenAiTokenCountEstimator;
import dev.langchain4j.store.embedding.EmbeddingStoreIngestor;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import org.jboss.logging.Logger;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

@Singleton
public class Ingestor {

    @Inject
    InMemoryEmbeddingStore<TextSegment> store;

    @Inject
    AllMiniLmL6V2EmbeddingModel embeddingModel;

    @Inject
    Logger logger;

    public void ingestPolicy() throws IOException {

        logger.info("Ingesting Policies");

        Document faq = FileSystemDocumentLoader
                .loadDocument(Paths.get("src/main/resources", "flight_faq.txt"), new TextDocumentParser());

        DocumentSplitter documentSplitter = DocumentSplitters.recursive(80, 0,
                new OpenAiTokenCountEstimator(OpenAiChatModelName.GPT_4_O_MINI));
        EmbeddingStoreIngestor ingestor = EmbeddingStoreIngestor.builder()
                .embeddingStore(store)
                .embeddingModel(embeddingModel)
                .documentSplitter(documentSplitter)
                .build();

        ingestor.ingest(faq);
    }

}
