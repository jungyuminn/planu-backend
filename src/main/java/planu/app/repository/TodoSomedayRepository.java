package planu.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import planu.app.entity.TodoSomeday;

import java.util.List;

@Repository
public interface TodoSomedayRepository extends JpaRepository<TodoSomeday, Long> {
    List<TodoSomeday> findByUserReferenceId(String userReferenceId);
    void deleteByCategoryId(Long categoryId);
}
