package com.aiproject.demo;

import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ChatService {
    @Autowired
    private ChatModel chatModel;
    public String getResponse(String prompt){
        return chatModel.call(prompt);
    }

    public String getResponseOptions(String prompt) {

        Prompt p = new Prompt(
                new UserMessage(prompt),
                OllamaChatOptions.builder()
                        .model("codellama:7b")
                        .temperature(0.7)
                        .build()
        );

        return chatModel.call(p)
                .getResult()
                .getOutput()
                .getText();
    }
}
