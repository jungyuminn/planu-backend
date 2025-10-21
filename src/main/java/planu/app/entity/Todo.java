package planu.app.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "todo")
@Data
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Todo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "todo_id")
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

    @ElementCollection
    @CollectionTable(name = "todo_dates", joinColumns = @JoinColumn(name = "todo_id"))
    @Column(name = "dates", nullable = false)
    private List<LocalDate> dates = new ArrayList<>();

    @Column(name = "start_time", nullable = false)
    private LocalTime startTime;

    @Column(name = "end_time", nullable = false)
    private LocalTime endTime;

    @Column(name = "completed", nullable = false)
    private boolean completed = false;

    @Column(name = "fixed", nullable = false)
    private boolean fixed = false;

    private Todo(String userReferenceId, Category category, String title, String memo, List<LocalDate> dates, LocalTime startTime, LocalTime endTime, boolean fixed) {
        this.userReferenceId = userReferenceId;
        this.category = category;
        this.title = title;
        this.memo = memo;
        this.startTime = startTime;
        this.endTime = endTime;
        this.dates = dates;
        this.fixed = fixed;
    }

    public static Todo of(String userReferenceId, Category category, String title, String memo, List<LocalDate> dates, LocalTime startTime, LocalTime endTime, boolean fixed) {
        return new Todo(userReferenceId, category, title, memo, dates, startTime, endTime, fixed);
    }
}
