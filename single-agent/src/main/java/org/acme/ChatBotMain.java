package org.acme;


import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

import java.util.concurrent.TimeUnit;

public class ChatBotMain implements QuarkusApplication {

    @Inject
    ChatBot chatBot;

    @Override
    public int run(String... args) throws Exception {

        String response;
        //response = chatBot.chat("what time is my flight?");
        //System.out.println(response);

        //TimeUnit.SECONDS.sleep(2);

        //response = chatBot.chat("Am I allowed to update my flight to something sooner?");
        //System.out.println(response);

        //TimeUnit.SECONDS.sleep(2);

        //response = chatBot.chat("Update my flight to sometime next week then");
        //System.out.println(response);

        response = chatBot.chat("What about lodging for my trip?");
        System.out.println(response);

        return 0;
    }
}
