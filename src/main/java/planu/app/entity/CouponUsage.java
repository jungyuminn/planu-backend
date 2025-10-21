package planu.app.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "coupon_usage")
@Data
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class CouponUsage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "coupon_usage_id")
    private Long id;

    @Column(name = "user_reference_id", length = 36, nullable = false)
    private String userReferenceId;

    @ManyToOne
    @JoinColumn(name = "coupon_id", nullable = false)
    private Coupon coupon;

    private CouponUsage(String userReferenceId, Coupon coupon) {
        this.userReferenceId = userReferenceId;
        this.coupon = coupon;
    }

    public static CouponUsage of(String userReferenceId, Coupon coupon) {
        return new CouponUsage(userReferenceId, coupon);
    }
}
