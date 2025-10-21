package planu.app.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "purchase_color")
@Data
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class PurchaseColor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "purchase_color_id")
    private Long id;

    @Column(name = "user_reference_id", length = 36, nullable = false)
    private String userReferenceId;

    @ManyToOne
    @JoinColumn(name = "shop_color_id", nullable = false)
    private ShopColor shopColor;

    @Column(name = "purchase_at", nullable = false, updatable = false)
    private LocalDateTime purchaseAt;

    @PrePersist
    protected void onCreate() {
        purchaseAt = LocalDateTime.now();
    }

    private PurchaseColor(String userReferenceId, ShopColor shopColor) {
        this.userReferenceId = userReferenceId;
        this.shopColor = shopColor;
    }

    public static PurchaseColor of(String userReferenceId, ShopColor shopColor) {
        return new PurchaseColor(userReferenceId, shopColor);
    }
}
