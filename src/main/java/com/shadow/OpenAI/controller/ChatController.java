package com.shadow.OpenAI.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/openApi")
@Slf4j
public class ChatController {
	
	private final ChatClient chatClient;
	
//	@Value("${spring.ai.openai.api-key}")
//	String key;
	
	public ChatController(ChatClient.Builder chatClientBuilder) {
		this.chatClient = chatClientBuilder.build();
	}
	
	 @GetMapping("/chat")
	    public String chat(@RequestParam("message") String message) {
	        return chatClient.prompt(message).call().content();
	    }
	 
	 @GetMapping("/test")
	    public String test(@RequestParam("message") String message) {
	        return message;
	    }
}
