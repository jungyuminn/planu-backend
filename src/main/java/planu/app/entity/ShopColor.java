package planu.app.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Arrays;
import java.util.List;

@Entity
@Table(name = "shop_color")
@Data
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ShopColor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "shop_color_id")
    private Long id;

    @Column(name = "title", length = 10, nullable = false)
    private String title;

    @Column(name = "description", length = 30, nullable = false)
    private String description;

    @Column(name = "color_codes", length = 1024, nullable = false)
    private String colorCodes;

    @Column(name = "price", nullable = false)
    private int price;

    @Column(name = "tag", length = 10, nullable = false)
    private String tag;

    public List<String> getColorCodesAsList() {
        return Arrays.asList(colorCodes.split(","));
    }

    public void setColorCodesFromList(List<String> colors) {
        this.colorCodes = String.join(",", colors);
    }

    private ShopColor(String title, String description, List<String> colorCodes, int price, String tag) {
        this.title = title;
        this.description = description;
        setColorCodesFromList(colorCodes);
        this.price = price;
        this.tag = tag;
    }

    public static ShopColor of(String title, String description, List<String> colorCodes, int price, String tags) {
        return new ShopColor(title, description, colorCodes, price, tags);
    }
}
