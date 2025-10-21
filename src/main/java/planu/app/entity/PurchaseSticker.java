package planu.app.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "purchase_sticker")
@Data
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class PurchaseSticker {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "purchase_sticker_id")
    private Long id;

    @Column(name = "user_reference_id", length = 36, nullable = false)
    private String userReferenceId;

    @ManyToOne
    @JoinColumn(name = "shop_sticker_id", nullable = false)
    private ShopSticker shopSticker;

    @Column(name = "purchase_at", nullable = false, updatable = false)
    private LocalDateTime purchaseAt;

    @PrePersist
    protected void onCreate() {
        purchaseAt = LocalDateTime.now();
    }

    private PurchaseSticker(String userReferenceId, ShopSticker shopSticker) {
        this.userReferenceId = userReferenceId;
        this.shopSticker = shopSticker;
    }

    public static PurchaseSticker of(String userReferenceId, ShopSticker shopSticker) {
        return new PurchaseSticker(userReferenceId, shopSticker);
    }
}
