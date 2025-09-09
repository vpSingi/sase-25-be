package rs.ac.sinidunum.AlterRecipe.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import rs.ac.sinidunum.AlterRecipe.entities.RecipeType;
import rs.ac.sinidunum.AlterRecipe.repositories.RecipeTypeRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class RecipeTypeService {
    private final RecipeTypeRepository recipeTypeRepository;

    public List<RecipeType> getAllRecipeTypes() {
        return recipeTypeRepository.findAll();
    }
}
