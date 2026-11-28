package com.codegnan.genaidemo01.Service;

import java.util.Map;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.stereotype.Service;

@Service
public class PoetryService {
	
	//prompt templatre
	// chatclient
	
	
	private final ChatClient chatClient;
	
	
	public PoetryService(ChatClient.Builder builder) {
		this.chatClient = builder.build();
		
	}
	
	
	private static final PromptTemplate
	promptTemplate = new PromptTemplate(

			"""
			you are professional 
			
			write a {genere} poem about {theme}.
			
			the poem must follow the conventions of
			{genre}.
			
			""");

	
	// genrate method 
	
	public String generate(String genre,String theme) {
		
		Prompt prompt = promptTemplate
				.create(Map.of("genre",genre,
						"theme",theme));
		return chatClient.prompt(prompt).call().content();
	}
}
