package rs.ac.sinidunum.AlterRecipe.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import rs.ac.sinidunum.AlterRecipe.entities.RecipeType;
import rs.ac.sinidunum.AlterRecipe.services.RecipeTypeService;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping(path = "/api/recipe-types")
@AllArgsConstructor
public class RecipeTypeController {

    private final RecipeTypeService recipeTypeService;

    @GetMapping
    public List<RecipeType> getAllRecipeTypes() {

        return recipeTypeService.getAllRecipeTypes();
    }
}
