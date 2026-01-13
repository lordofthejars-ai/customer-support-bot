package org.acme.ai;


import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import org.eclipse.microprofile.faulttolerance.Retry;

import java.time.temporal.ChronoUnit;

public interface CategoryRouter {

    @UserMessage("""
        Analyze the following user request and categorize it as 'flight', or 'hotel'.
        In case the request doesn't belong to any of those categories categorize it as 'unknown'.
        Reply with only one of those words and nothing else.
        The user request is: '{{request}}'.
        """)
    @Agent(value = "Categorizes a user request", outputKey = "category")
    @Retry(delay = 2, delayUnit = ChronoUnit.SECONDS)
    RequestCategory classify(@V("request") String request);

}
