package com.example.springailab.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

/**
 * Service backed by Spring AI's {@link ChatClient}.
 */
@Service
public class AiChatService {

    private final ChatClient chatClient;

    public AiChatService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder
                .defaultSystem("You are a helpful, concise assistant.")
                .build();
    }

    /**
     * Sends a user prompt to the configured chat model and returns the text response.
     *
     * @param prompt user input prompt
     * @return model response text
     */
    public String chat(String prompt) {
        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }
}
