package rs.ac.sinidunum.AlterRecipe.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import rs.ac.sinidunum.AlterRecipe.entities.Recipe;
import rs.ac.sinidunum.AlterRecipe.repositories.RecipeRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class RecipeService {

    private final RecipeRepository recipeRepository;
    public List<Recipe> getAllRecipes() {
        return recipeRepository.findAll();
    }

    public Optional<Recipe> getRecipeById(Integer id) {
        return recipeRepository.findById(id);
    }

    public Recipe createRecipe(Recipe recipe) {
        recipe.setId(null);
        recipe.setCreatedAt(LocalDateTime.now());
        recipe.setUpdatedAt(null);
        return recipeRepository.save(recipe);
    }

    public Recipe updateRecipe(Integer id, Recipe recipe) {
        Optional<Recipe> existingRecipe = recipeRepository.findById(id);
        existingRecipe.orElseThrow(() -> new RuntimeException("Recipe wasn't found. Can't update nonexistent recipe!"));
        return recipeRepository.save(applyExistingToIncoming(existingRecipe.get(), recipe));
    }

    private Recipe applyExistingToIncoming(Recipe existing, Recipe incoming) {
        incoming.setId(existing.getId());
        incoming.setCreatedAt(existing.getCreatedAt());
        incoming.setUpdatedAt(LocalDateTime.now());
        return incoming;
    }

    public void deleteRecipe(Integer id) {
        Optional<Recipe> existingRecipe = recipeRepository.findById(id);
        existingRecipe.orElseThrow(() -> new RuntimeException("Recipe wasn't found. Can't delete nonexistent recipe!"));
        recipeRepository.deleteById(id);
    }
}
