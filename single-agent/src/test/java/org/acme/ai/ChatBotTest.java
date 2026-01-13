package org.acme.ai;

import dev.langchain4j.agentic.scope.ResultWithAgenticScope;
import dev.langchain4j.store.memory.chat.InMemoryChatMemoryStore;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.acme.ChatBot;
import org.acme.DbPreparation;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;

import static org.assertj.core.api.Assertions.assertThat;

@QuarkusTest
public class ChatBotTest {

    @Inject
    ChatBot chatBot;

    @Test
    public void shouldGetFlightInformation() {
        String query = "what time is my flight?";

        String response = chatBot.chat(query);

        assertThat(response).contains("LX0112");
    }

}
