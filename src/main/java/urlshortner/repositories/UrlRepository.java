package urlshortner.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import urlshortner.models.Url;

import java.util.List;
import java.util.Optional;

@Repository
public interface UrlRepository extends JpaRepository<Url, Long> {
    // Spring Boot automatically writes the SQL for this based on the method name
    Optional<Url> findByShortHash(String shortHash);
    List<Url> findByOwnerIdOrderByCreatedAtDesc(Long ownerId);
}