package com.example.springapp.config;

import com.example.springapp.model.Recipe;
import com.example.springapp.repository.RecipeRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

@Component
public class DataLoader implements CommandLineRunner {

    private final RecipeRepository repository;

    public DataLoader(RecipeRepository repository) {
        this.repository = repository;
    }

   @Override
public void run(String... args) throws Exception {

    if (repository.count() > 0) {
        System.out.println("Recipes already loaded. Skipping import.");
        return;
    }

    ObjectMapper mapper = new ObjectMapper();

    InputStream input = getClass()
            .getResourceAsStream("/recipes.json");

    if (input == null) {
        System.out.println("recipes.json not found!");
        return;
    }

    Map<String, Recipe> recipeMap = mapper.readValue(
            input,
            new TypeReference<Map<String, Recipe>>() {}
    );

    List<Recipe> validRecipes = new ArrayList<>();

    for (Recipe recipe : recipeMap.values()) {

        // Skip null recipe
        if (recipe == null) continue;

        // Skip invalid title
        if (recipe.getTitle() == null || recipe.getTitle().trim().isEmpty()) {
            System.out.println("Skipping recipe with empty title");
            continue;
        }

        // Fix null prep_time
        if (recipe.getPrep_time() == null) {
            recipe.setPrep_time(0);
        }

        // Fix null cook_time
        if (recipe.getCook_time() == null) {
            recipe.setCook_time(0);
        }

        // Always calculate total_time
        recipe.setTotal_time(
                recipe.getPrep_time() + recipe.getCook_time()
        );

        validRecipes.add(recipe);
    }

    repository.saveAll(validRecipes);

    System.out.println("Loaded recipes: " + validRecipes.size());
}
}