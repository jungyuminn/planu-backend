package planu.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import planu.app.entity.PurchaseColor;

import java.util.List;

@Repository
public interface PurchaseColorRepository extends JpaRepository<PurchaseColor, Long> {
    List<PurchaseColor> findByUserReferenceId(String userReferenceId);

    @Query("SELECT p.shopColor, COUNT(p) AS purchaseColorCount " +
            "FROM PurchaseColor p " +
            "GROUP BY p.shopColor " +
            "ORDER BY purchaseColorCount DESC")
    List<Object[]> findShopColorOrderedBySales();
}