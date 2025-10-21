package planu.app.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "sticker")
@Data
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Sticker {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sticker_id")
    private Long id;

    @Column(name = "user_reference_id", length = 36, nullable = false)
    private String userReferenceId;

    @Column(name = "image_url", length = 255, nullable = false)
    private String imageUrl;

    @Column(name = "date", nullable = false)
    private LocalDate date;

    public Sticker(String userReferenceId, String imageUrl, LocalDate date) {
        this.userReferenceId = userReferenceId;
        this.imageUrl = imageUrl;
        this.date = date;
    }

    public static Sticker of(String userReferenceId, String imageUrl, LocalDate date) {
        return new Sticker(userReferenceId, imageUrl, date);
    }
}
