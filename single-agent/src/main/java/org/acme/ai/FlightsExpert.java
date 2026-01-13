package org.acme.ai;


import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import io.quarkiverse.langchain4j.ToolBox;
import org.acme.persistence.PassengerFlightInfo;
import org.acme.rag.PoliciesRetrievalAugmentatorTool;
import org.eclipse.microprofile.faulttolerance.Retry;

import java.time.temporal.ChronoUnit;

public interface FlightsExpert {

    @SystemMessage("""
            You are a specialized assistant for handling flight information.
            
            Some requests the user might ask are:
            
            - What time is my flight?
            - Am I allowed to update my flight to something sooner?
            - Update my fight to next week.
            
            User should provide you at least the passenger id to get the flight information.
            
            If you need the details of the user flight you can use a tool to get them.
            If you are using a RAG tool send the original user request.

            If you need more information or the customer changes their mind, escalate the task back to the main assistant.
            Use the provided tools to search for flights, flight details, or update tickets.
            
            """)
    @UserMessage("""
            The user request is: '{{request}}'.

            Current time in ISO-8601 format: {{time}}.
          
            "
        """)
    @ToolBox({FlightTools.class, PoliciesRetrievalAugmentatorTool.class})
    @Agent(value = "A flight expert for booking and rescheduling flights", outputKey = "response")
    @Retry(delay = 2, delayUnit = ChronoUnit.SECONDS)
    String flight(@MemoryId String userId, @V("request") String request, @V("time") String time);

}
