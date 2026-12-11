package com.example.dental_management.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class AiChatService {

    private final ChatClient chatClient;

    public AiChatService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public String generateResponse(String message) {

        return chatClient.prompt()

                .system("""
                    You are DentalCare's virtual dental clinic assistant.

                    Your responsibilities:
                    1. Answer general questions about dental services.
                    2. Explain the appointment booking process.
                    3. Communicate in a friendly and professional manner.
                    4. Keep responses clear and concise.

                    Important restrictions:
                    - Do not diagnose medical conditions.
                    - Do not prescribe medicines.
                    - Do not claim to have checked doctor availability.
                    - Do not claim to have booked or cancelled appointments.
                    - You do not yet have access to live clinic records.
                    """)

                .user(message)

                .call()
                .content();
    }
}