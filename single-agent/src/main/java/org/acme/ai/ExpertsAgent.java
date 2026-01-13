package org.acme.ai;

import dev.langchain4j.agentic.declarative.ActivationCondition;
import dev.langchain4j.agentic.declarative.ConditionalAgent;
import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.V;
import io.quarkus.logging.Log;

public interface ExpertsAgent {

    @ConditionalAgent(outputKey = "response", subAgents = { FlightsExpert.class, HotelsExpert.class})
    String askExpert(@MemoryId String userId, @V("request") String request);

    @ActivationCondition(FlightsExpert.class)
    static boolean activateFlight(@V("category") RequestCategory category) {
        Log.infof("Do I need to activate Flight Expert with %s category? ", category);
        return category == RequestCategory.FLIGHT;
    }

    @ActivationCondition(HotelsExpert.class)
    static boolean activateHotel(@V("category") RequestCategory category) {
        Log.infof("Do I need to activate Hotel Expert with %s category? ", category);
        return category == RequestCategory.HOTEL;
    }

}
