package rs.ac.sinidunum.AlterRecipe.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import rs.ac.sinidunum.AlterRecipe.entities.Ingredient;
import rs.ac.sinidunum.AlterRecipe.repositories.IngredientRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class IngredientService {

    private final IngredientRepository ingredientRepository;
    public List<Ingredient> getAllIngredients() {
        return ingredientRepository.findAll();
    }

    public Optional<Ingredient> getIngredientById(Integer id) {
        return ingredientRepository.findById(id);
    }

    public Ingredient createIngredient(Ingredient ingredient) {
        ingredient.setId(null);
        ingredient.setCreatedAt(LocalDateTime.now());
        ingredient.setUpdatedAt(null);
        return ingredientRepository.save(ingredient);
    }

    public Ingredient updateIngredient(Integer id, Ingredient ingredient) {
        Optional<Ingredient> existingIngredient = ingredientRepository.findById(id);
        existingIngredient.orElseThrow(() -> new RuntimeException("Ingredient wasn't found. Can't update nonexistent ingredient!"));
        return ingredientRepository.save(applyExistingToIncoming(existingIngredient.get(), ingredient));
    }

    private Ingredient applyExistingToIncoming(Ingredient existing, Ingredient incoming) {
        incoming.setId(existing.getId());
        incoming.setCreatedAt(existing.getCreatedAt());
        incoming.setUpdatedAt(LocalDateTime.now());
        return incoming;
    }

    public void deleteIngredient(Integer id) {
        Optional<Ingredient> existingIngredient = ingredientRepository.findById(id);
        existingIngredient.orElseThrow(() -> new RuntimeException("Ingredient wasn't found. Can't delete nonexistent ingredient!"));
        ingredientRepository.deleteById(id);
    }
}
