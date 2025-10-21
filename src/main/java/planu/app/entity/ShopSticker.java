package planu.app.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "shop_sticker")
@Data
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ShopSticker {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "shop_sticker_id")
    private Long id;

    @Column(name = "title", length = 10, nullable = false)
    private String title;

    @Column(name = "description", length = 30, nullable = false)
    private String description;

    @ElementCollection
    @Column(name = "image_urls", length = 255, nullable = false)
    private List<String> imageUrls;

    @Column(name = "price", nullable = false)
    private int price;

    @Column(name = "tag", length = 10, nullable = false)
    private String tag;

    @Column(name = "created_by", length = 10, nullable = false)
    private String createdBy;

    private ShopSticker(String title, String description, List<String> imageUrls, int price, String tag, String createdBy) {
        this.title = title;
        this.description = description;
        this.imageUrls = imageUrls;
        this.price = price;
        this.tag = tag;
        this.createdBy = createdBy;
    }

    public static ShopSticker of(String title, String description, List<String> imageUrls, int price, String tag, String createdBy) {
        return new ShopSticker(title, description, imageUrls, price, tag, createdBy);
    }
}
