package planu.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import planu.app.entity.PurchaseSticker;

import java.util.List;

@Repository
public interface PurchaseStickerRepository extends JpaRepository<PurchaseSticker, Long> {
    List<PurchaseSticker> findByUserReferenceId(String userReferenceId);

    @Query("SELECT p.shopSticker, COUNT(p) AS purchaseStickerCount " +
            "FROM PurchaseSticker p " +
            "GROUP BY p.shopSticker " +
            "ORDER BY purchaseStickerCount DESC")
    List<Object[]> findShopStickerOrderedBySales();
}