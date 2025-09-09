package rs.ac.sinidunum.AlterRecipe.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity(name = "ingredient")
@Data
@NoArgsConstructor
public class Ingredient {
    @Id
    @Column(name = "ingredient_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    @Column(name = "calories")
    private Integer caloriesPerHundredGrams;

    @Column(name = "carbs")
    private Integer carbsPerHundredGrams;

    @Column(name = "fats")
    private Integer fatsPerHundredGrams;

    @Column(name = "proteins")
    private Integer proteinsPerHundredGrams;

    @JsonIgnore
    @ManyToMany(mappedBy = "ingredients")
    private List<Recipe> recipes;

    @JsonIgnore
    private LocalDateTime createdAt;

    @JsonIgnore
    private LocalDateTime updatedAt;
}
