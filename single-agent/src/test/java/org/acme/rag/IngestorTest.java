package org.acme.rag;


import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

import java.io.IOException;


@QuarkusTest
public class IngestorTest {

    @Inject
    InMemoryEmbeddingStore<TextSegment> store;

    @Inject
    Ingestor ingestor;

    @Test
    public void shouldPopulateEmbeddingStore() throws IOException {
        String content = store.serializeToJson();
        System.out.println(content);

    }

}
