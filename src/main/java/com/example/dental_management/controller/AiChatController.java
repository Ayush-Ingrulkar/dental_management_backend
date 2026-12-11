package com.example.dental_management.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dental_management.dto.AiChatRequest;
import com.example.dental_management.dto.AiChatResponse;
import com.example.dental_management.service.AiChatService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/ai")
public class AiChatController {
	private final AiChatService aiChatService;
	public AiChatController(AiChatService aiChatService) {
		this.aiChatService = aiChatService;
		
	}
	@PostMapping("/chat")
	 public AiChatResponse chat(@Valid @RequestBody AiChatRequest request) {

        String reply = aiChatService.generateResponse(
                request.getMessage()
        );

        return new AiChatResponse(reply);
    }
	
}
