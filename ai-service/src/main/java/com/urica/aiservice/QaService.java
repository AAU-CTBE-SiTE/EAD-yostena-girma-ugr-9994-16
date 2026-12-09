package com.urica.aiservice;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;

@Service
public class QaService {

    private final ChatClient chatClient;
    private final OrderDataClient orderDataClient;

    public QaService(ObjectProvider<ChatClient.Builder> chatClientBuilderProvider, OrderDataClient orderDataClient) {
        ChatClient.Builder builder = chatClientBuilderProvider.getIfAvailable();
        this.chatClient = builder != null ? builder.build() : null;
        this.orderDataClient = orderDataClient;
    }

    public String ask(String question) {
        if (chatClient == null) {
            throw new IllegalStateException("Ollama ChatClient is not configured");
        }
        List<String> facts = orderDataClient.whoOrdersWhat();
        String dataset = facts.stream().collect(Collectors.joining("\n"));

        return chatClient.prompt()
                .system("""
                        You answer questions only from the order dataset below.
                        For count questions, reply with a short sentence that includes the number.
                        For who-orders-what questions, reply using lines like:
                        Customer {id} has ordered {product}
                        Do not invent customers or products.
                        Dataset:
                        %s
                        """.formatted(dataset))
                .user(question)
                .call()
                .content();
    }

}
