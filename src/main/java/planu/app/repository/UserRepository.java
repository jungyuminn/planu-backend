package planu.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import planu.app.entity.Platform;
import planu.app.entity.User;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    List<User> findByName(String name);
    Optional<User> findByUserReferenceId(String userReferenceId);
    Optional<User> findByEmailAndPlatform(String email, Platform platform);
}
