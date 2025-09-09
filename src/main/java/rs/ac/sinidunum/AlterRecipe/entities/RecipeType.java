package rs.ac.sinidunum.AlterRecipe.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity(name = "recipe_type")
@Data
@NoArgsConstructor
public class RecipeType {
    @Id
    @Column(name = "recipe_type_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String type;
}
