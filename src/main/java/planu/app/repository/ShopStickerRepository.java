package planu.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import planu.app.entity.ShopSticker;

@Repository
public interface ShopStickerRepository extends JpaRepository<ShopSticker, Long> {

}