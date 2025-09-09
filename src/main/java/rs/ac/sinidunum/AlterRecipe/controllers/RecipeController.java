package rs.ac.sinidunum.AlterRecipe.controllers;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import rs.ac.sinidunum.AlterRecipe.entities.Recipe;
import rs.ac.sinidunum.AlterRecipe.services.RecipeService;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin
@RequestMapping( path = "/api/recipes")
@AllArgsConstructor
public class RecipeController {
    private final RecipeService recipeService;

    @GetMapping
    public List<Recipe> getAllRecipes() {
        return recipeService.getAllRecipes();
    }

    @GetMapping(path = "/{id}")
    public Recipe getRecipeById(@PathVariable Integer id) {
        try {
            Optional<Recipe> recipeOptional = recipeService.getRecipeById(id);
            recipeOptional.orElseThrow(() -> new RuntimeException("Recipe wasn't found!"));
            return recipeOptional.get();
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }

    @PostMapping
    public Recipe createRecipe(@RequestBody Recipe recipe) {
        return recipeService.createRecipe(recipe);
    }

    @PutMapping(path = "/{id}")
    public Recipe updateRecipe(@PathVariable Integer id, @RequestBody Recipe recipe) {
        try {
            return recipeService.updateRecipe(id, recipe);
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }

    }

    @DeleteMapping(path = "/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT) //HTTP 204
    public void deleteRecipe(@PathVariable Integer id) {
        try {
            recipeService.deleteRecipe(id);
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }

}
