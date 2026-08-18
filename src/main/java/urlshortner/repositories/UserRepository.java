package urlshortner.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import urlshortner.models.User;

import java.util.Optional;
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Spring Boot automatically writes the SQL for this based on the method name
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
}