package as.instagram_home_worke.entity;

import as.instagram_home_worke.enums.Gender;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "users_info")

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserInfo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String fullName;
    String biography;
    @Enumerated(EnumType.STRING)
    Gender gender;
    String image;

    @OneToOne
    @JoinColumn(name = "user_id")
    User user;
}
