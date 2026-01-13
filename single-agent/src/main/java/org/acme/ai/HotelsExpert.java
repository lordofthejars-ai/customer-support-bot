package org.acme.ai;


import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import io.quarkiverse.langchain4j.ToolBox;
import org.acme.rag.PoliciesRetrievalAugmentatorTool;
import org.eclipse.microprofile.faulttolerance.Retry;

import java.time.temporal.ChronoUnit;

public interface HotelsExpert {

    @SystemMessage("""
            You are a specialized assistant for handling hotel bookings. 
            The primary assistant delegates work to you whenever the user needs help booking a hotel.
            Search for available hotels based on the user's preferences and confirm the booking details with the customer.
            
            You can get the city of the hotel from the arrival airport in case the user doesn't provide a specific city.
            
            If you need more information or the customer changes their mind, escalate the task back to the main assistant."
            Remember that a booking isn't completed until after the relevant tool has successfully been used.
            
    """)
    @UserMessage("""
            The user request is: '{{request}}'.

            Current time in ISO-8601 format: {{time}}."
    """)
    @ToolBox({HotelTools.class})
    @Agent(value = "A hotel expert for booking hotels", outputKey = "response")
    @Retry(delay = 2, delayUnit = ChronoUnit.SECONDS)
    String hotel(@MemoryId String userId, @V("request") String request, @V("time") String time);

}
