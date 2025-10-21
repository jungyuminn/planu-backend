package planu.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import planu.app.entity.ShopColor;

@Repository
public interface ShopColorRepository extends JpaRepository<ShopColor, Long> {

}