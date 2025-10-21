package planu.app.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "category")
@Data
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "category_id")
    private Long id;

    @Column(name = "user_reference_id", length = 36, nullable = false)
    private String userReferenceId;

    @Column(name = "name", length = 10, nullable = false)
    private String name;

    @Column(name = "color", length = 8, nullable = false)
    private String color;

    @Column(name = "is_private", nullable = false)
    private boolean isPrivate = false;

    @OneToMany(mappedBy = "category")
    private List<Todo> todos;

    private Category(String userReferenceId, String name, String color, boolean isPrivate) {
        this.userReferenceId = userReferenceId;
        this.name = name;
        this.color = color;
        this.isPrivate = isPrivate;
    }

    public static Category of(String userReferenceId, String name, String color, boolean isPrivate) {
        return new Category(userReferenceId, name, color, isPrivate);
    }
}
