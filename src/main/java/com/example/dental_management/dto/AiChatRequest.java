package com.example.dental_management.dto;

import jakarta.validation.constraints.NotBlank;

public class AiChatRequest {
	@NotBlank(message = "Message cannot  be Empty")
	private String message;
	 public String getMessage() {
		 return message;
	 }
	 public void setMessage(String message) {
		 this.message = message;
	 }
	
}
