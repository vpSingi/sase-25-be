package rs.ac.sinidunum.AlterRecipe.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity(name = "recipe")
@Data
@NoArgsConstructor
public class Recipe {

    @Id
    @Column(name = "recipe_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    private String instructions;

    @ManyToMany
    @JoinTable(
            name = "recipe_ingredient",
            joinColumns = @JoinColumn(name = "recipe_id", referencedColumnName = "recipe_id"),
            inverseJoinColumns = @JoinColumn(name = "ingredient_id"))
    private List<Ingredient> ingredients;

    private Integer totalCalories;

    private Integer totalCarbs;

    private Integer totalFats;

    private Integer totalProteins;

    @ManyToOne
    @JoinColumn(name = "recipe_type_id")
    private RecipeType recipeType;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}
