package planu.app.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "todo_someday")
@Data
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class TodoSomeday {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "todo_someday_id")
    private Long id;

    @Column(name = "user_reference_id", length = 36, nullable = false)
    private String userReferenceId;

    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @Column(name = "title", length = 30, nullable = false)
    private String title;

    @Column(name = "memo", length = 100)
    private String memo;

    @Column(name = "completed", nullable = false)
    private boolean completed = false;

    @Column(name = "fixed", nullable = false)
    private boolean fixed = false;

    private TodoSomeday(String userReferenceId, Category category, String title, String memo, boolean fixed) {
        this.userReferenceId = userReferenceId;
        this.category = category;
        this.title = title;
        this.memo = memo;
        this.fixed = fixed;
    }

    public static TodoSomeday of(String userReferenceId, Category category, String title, String memo, boolean fixed) {
        return new TodoSomeday(userReferenceId, category, title, memo, fixed);
    }
}