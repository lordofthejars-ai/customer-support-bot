package org.acme;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import dev.langchain4j.agentic.scope.ResultWithAgenticScope;
import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.store.memory.chat.InMemoryChatMemoryStore;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import org.acme.ai.ExpertRouterAgent;
import org.acme.flight.FlightController;
import org.acme.persistence.PassengerFlightInfo;

import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Singleton
public class ChatBot {

    @Inject
    ExpertRouterAgent expertRouterAgent;

    @Inject
    InMemoryChatMemoryStore inMemoryChatMemoryStore;

    @Inject
    FlightController flightController;

    @Inject
    ObjectMapper objectMapper;

    public String chat(String question) {
        User currentUser = getCurrentUser();

        List<ChatMessage> userMessages = inMemoryChatMemoryStore.getMessages(currentUser.userId());

        // We add to initial memory the passenger id
        // We could even fetch the initial flight information to avoid AIs to do rounds
        if(userMessages.isEmpty()) {
            userMessages.add(UserMessage.userMessage("My passenger id is %s".formatted(currentUser.passengerId())));

            PassengerFlightInfo passengerFlightInfo = this.flightController.fetchUserFlightInformation(currentUser.passengerId());
            try {
                userMessages.add(UserMessage.userMessage(objectMapper.writeValueAsString(passengerFlightInfo)));
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }

            inMemoryChatMemoryStore.updateMessages(currentUser.userId(), userMessages);
        }

        OffsetDateTime now = OffsetDateTime.now();

        ResultWithAgenticScope<String> result = expertRouterAgent.ask(currentUser.userId(), question,
                now.format(DateTimeFormatter.ISO_OFFSET_DATE_TIME)
        );

        return result.result();

    }


    private User getCurrentUser() {
        return new User("1", DbPreparation.PASSENGER_ID);
    }

}
