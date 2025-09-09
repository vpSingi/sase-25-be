package rs.ac.sinidunum.AlterRecipe.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import rs.ac.sinidunum.AlterRecipe.entities.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {
    Optional<User> findByEmail(String email);
    //Optional<User> findByUsername(String username);
}
