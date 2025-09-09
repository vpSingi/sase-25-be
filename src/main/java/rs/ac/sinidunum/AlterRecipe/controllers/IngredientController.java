package rs.ac.sinidunum.AlterRecipe.controllers;

import lombok.AllArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import rs.ac.sinidunum.AlterRecipe.entities.Ingredient;
import rs.ac.sinidunum.AlterRecipe.services.IngredientService;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin
@RequestMapping(path = "/api/ingredients")
@AllArgsConstructor
public class IngredientController {
    private final IngredientService ingredientService;

    @GetMapping
    public List<Ingredient> getAllIngredients() {
        return ingredientService.getAllIngredients();
    }

    @GetMapping(path = "/{id}")
    public Ingredient getIngredientById(@PathVariable Integer id) {
        try {
            Optional<Ingredient> ingredientOptional = ingredientService.getIngredientById(id);
            ingredientOptional.orElseThrow(() -> new RuntimeException("Ingredient wasn't found!"));
            return ingredientOptional.get();
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }

    @PostMapping
    public Ingredient createIngredient(@RequestBody Ingredient ingredient) {
        return ingredientService.createIngredient(ingredient);
    }

    @PutMapping(path = "/{id}")
    public Ingredient updateIngredient(@PathVariable Integer id, @RequestBody Ingredient ingredient) {
        try {
            return ingredientService.updateIngredient(id, ingredient);
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }

    }

    @DeleteMapping(path = "/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT) //HTTP 204
    public void deleteIngredient(@PathVariable Integer id) {
        try {
            ingredientService.deleteIngredient(id);
        } catch (DataIntegrityViolationException e) {
          throw new ResponseStatusException(HttpStatus.CONFLICT, e.getMessage());
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }
}
