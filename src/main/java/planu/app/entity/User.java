package planu.app.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@Table(name = "auth_user")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 255, nullable = false, unique = true)
    private String userReferenceId;

    @Column(length = 255, nullable = false)
    private String email;

    @Column(length = 255, nullable = false)
    private String password;

    @Column(length = 255, nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(length = 100, nullable = false)
    private Role role = Role.USER;

    private boolean enabled;

    @Column(length = 255)
    private String profileImageUrl;

    @Enumerated(EnumType.STRING)
    @Column(length = 10, nullable = false)
    private Platform platform;

    @Column(length = 100)
    private String introduction;

    @Column(nullable = false)
    private int starCandy;

    @Column(nullable = false)
    private boolean isPrivate = false;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @ManyToMany
    @JoinTable(
            name = "user_following",
            joinColumns = @JoinColumn(name = "user_email"),
            inverseJoinColumns = @JoinColumn(name = "follower_email")
    )
    private List<User> following = new ArrayList<>();

    @ManyToMany(mappedBy = "following")
    private List<User> followers = new ArrayList<>();

    private User(String userReferenceId, String email, String password, String name, Role role, boolean enabled, String profileImageUrl, Platform platform, String introduction, int starCandy, boolean isPrivate) {
        this.userReferenceId = userReferenceId;
        this.email = email;
        this.password = password;
        this.name = name;
        this.role = role;
        this.enabled = enabled;
        this.profileImageUrl = profileImageUrl;
        this.platform = platform;
        this.introduction = introduction;
        this.starCandy = starCandy;
        this.isPrivate = isPrivate;
    }

    public static User of(String email, String password, String name, Role role, Platform platform) {
        return new User(UUID.randomUUID().toString(), email, password, name, role, true, null, platform, null, 0, false);
    }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}