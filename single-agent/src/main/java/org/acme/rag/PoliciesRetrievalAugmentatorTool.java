package org.acme.rag;


import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.onnx.allminilml6v2.AllMiniLmL6V2EmbeddingModel;

import dev.langchain4j.rag.content.Content;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import dev.langchain4j.rag.query.Query;
import dev.langchain4j.store.embedding.EmbeddingSearchRequest;
import dev.langchain4j.store.embedding.EmbeddingSearchResult;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.jboss.logging.Logger;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class PoliciesRetrievalAugmentatorTool {

    @Inject
    Logger logger;

    private final ContentRetriever contentRetriever;
    private final InMemoryEmbeddingStore<TextSegment> store;
    private final AllMiniLmL6V2EmbeddingModel model;

    PoliciesRetrievalAugmentatorTool(InMemoryEmbeddingStore<TextSegment> store, AllMiniLmL6V2EmbeddingModel model) {
        this.store = store;
        this.model = model;
        contentRetriever = EmbeddingStoreContentRetriever.builder()
                .embeddingModel(model)
                .embeddingStore(store)
                .minScore(0.7)
                .maxResults(1)
                .build();
    }

    public String search(String query) {

        Query from = Query.from(query);
        List<Content> contents = contentRetriever.retrieve(from);
        return contents
                .stream()
                .map(c -> c.textSegment().text())
                .collect(Collectors.joining("\n\n"));
    }

    @Tool("RAG tool. Find information about flight policies about booking and cancellations")
    public String findInformationOnPolicyDocuments(
            @P("the user request") String request
    ) {

        logger.infof("> RAG call of Policies with query: %s", request);
        String content =  this.search(request);
        logger.infof("> RAG response: %s", content);

        return content;
    }

}
