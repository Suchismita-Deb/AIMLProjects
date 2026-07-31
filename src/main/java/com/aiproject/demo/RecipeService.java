package com.aiproject.demo;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class RecipeService {
    private final ChatModel chatModel;

    public RecipeService(ChatModel chatModel) {
        this.chatModel = chatModel;
    }

    public String createRecipe(String ingredients, String cuisine, String dietaryRestriction) {
        var template = """
                I want to create a recipe using the following ingredients:{ingredients}. 
                The cuisine type preferred is {cuisine}.
                Make the recipe and the title following the dietary restrictions : {dietaryRestriction}.
                """;
        PromptTemplate promptTemplate = new PromptTemplate(template);
        Map<String,Object> params = Map.of("ingredients",ingredients,"cuisine",cuisine,"dietaryRestriction",dietaryRestriction);
        Prompt prompt = promptTemplate.create(params);
        return chatModel.call(prompt).getResult().getOutput().getText();
    }
}
