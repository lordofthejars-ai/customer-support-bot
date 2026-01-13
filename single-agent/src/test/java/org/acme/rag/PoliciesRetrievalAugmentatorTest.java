package org.acme.rag;


import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

@QuarkusTest
public class PoliciesRetrievalAugmentatorTest {

    @Inject
    PoliciesRetrievalAugmentatorTool retrievalAugmentatorTool;

    @Test
    public void shouldRetrieveDocuments() {
        System.out.println(retrievalAugmentatorTool.search("Am I allowed to update my flight to something sooner?"));
    }


}
