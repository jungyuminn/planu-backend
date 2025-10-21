package planu.app.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "coupon")
@Data
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Coupon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "coupon_id")
    private Long id;

    @Column(length = 255, nullable = false, unique = true)
    private String couponCode;

    @Column(length = 30)
    private String description;

    @Column(nullable = false)
    private int rewardStarCandy;

    @Column(nullable = false)
    private LocalDateTime expirationDate;

    private Coupon(String couponCode, String description, int rewardStarCandy, LocalDateTime expirationDate) {
        this.couponCode = couponCode;
        this.description = description;
        this.rewardStarCandy = rewardStarCandy;
        this.expirationDate = expirationDate;
    }

    public static Coupon of(String couponCode, String description, int rewardStarCandy, LocalDateTime expirationDate) {
        return new Coupon(couponCode, description, rewardStarCandy, expirationDate);
    }
}
