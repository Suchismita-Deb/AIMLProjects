package com.aiproject.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class GenAIController {
    @Autowired
    private ChatService chatService;



    @Autowired
    private RecipeService  recipeService;
    @GetMapping("/hello")
    public String hello(){
        return "HELLO";
    }
    @GetMapping("/chat")
    public String chat(@RequestParam String prompt) {
        return chatService.getResponse(prompt);
    }
    @GetMapping("/chatOptions")
    public String chatOptions(@RequestParam String prompt) {
        return chatService.getResponseOptions(prompt);
    }
    @GetMapping("/recipeCreator")
    public String recipeCreator(@RequestParam String ingredients, @RequestParam(defaultValue="any") String cuisine, @RequestParam(defaultValue = "") String dietaryRestriction) {
        return recipeService.createRecipe(ingredients,cuisine,dietaryRestriction);
    }
}
