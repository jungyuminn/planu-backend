package planu.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import planu.app.entity.Coupon;
import planu.app.entity.CouponUsage;

import java.util.List;
import java.util.Optional;

@Repository
public interface CouponUsageRepository extends JpaRepository<CouponUsage, Long> {
    Optional<CouponUsage> findByUserReferenceIdAndCoupon(String userReferenceId, Coupon coupon);
    List<CouponUsage> findByUserReferenceId(String userReferenceId);
}
