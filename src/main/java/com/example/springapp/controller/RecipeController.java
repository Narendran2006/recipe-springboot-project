package com.example.springapp.controller;

import com.example.springapp.model.Recipe;
import com.example.springapp.service.RecipeService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/recipes")
public class RecipeController {

    private final RecipeService service;

    public RecipeController(RecipeService service) {
        this.service = service;
    }

    // POST /recipes
    @PostMapping
    public Recipe createRecipe(@Valid @RequestBody Recipe recipe) {
        return service.saveRecipe(recipe);
    }

    // GET /recipes/top
    @GetMapping("/top")
    public Map<String, List<Recipe>> getTopRecipes(
            @RequestParam(defaultValue = "5") int limit) {

        List<Recipe> recipes = service.getTopRecipes(limit);

        return Map.of("data", recipes);
    }
}