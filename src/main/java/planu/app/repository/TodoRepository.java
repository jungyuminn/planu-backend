package planu.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import planu.app.entity.Todo;

import java.util.List;

@Repository
public interface TodoRepository extends JpaRepository<Todo, Long> {
    List<Todo> findByUserReferenceId(String userReferenceId);
    boolean existsByIdAndUserReferenceId(Long id, String userReferenceId);
    void deleteByCategoryId(Long categoryId);
}
