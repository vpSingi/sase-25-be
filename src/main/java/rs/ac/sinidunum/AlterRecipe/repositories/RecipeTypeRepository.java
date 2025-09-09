package rs.ac.sinidunum.AlterRecipe.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import rs.ac.sinidunum.AlterRecipe.entities.RecipeType;

public interface RecipeTypeRepository  extends JpaRepository<RecipeType, Integer> {
}
