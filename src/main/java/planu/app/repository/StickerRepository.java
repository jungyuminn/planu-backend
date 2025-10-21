package planu.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import planu.app.entity.Sticker;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface StickerRepository extends JpaRepository<Sticker, Long> {
    List<Sticker> findByUserReferenceId(String userReferenceId);
    Sticker findByUserReferenceIdAndDate(String userReferenceId, LocalDate date);
}
