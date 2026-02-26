package com.example.springapp.service;

import com.example.springapp.model.Recipe;
import com.example.springapp.repository.RecipeRepository;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class RecipeService {

    private final RecipeRepository repository;

    public RecipeService(RecipeRepository repository) {
        this.repository = repository;
    }

    public Recipe saveRecipe(Recipe recipe) {

        // calculate total_time
        recipe.setTotal_time(recipe.getPrep_time() + recipe.getCook_time());

        return repository.save(recipe);
    }

    public List<Recipe> getTopRecipes(int limit) {
        return repository.findAllByOrderByRatingDesc()
                .stream()
                .limit(limit)
                .toList();
    }
}