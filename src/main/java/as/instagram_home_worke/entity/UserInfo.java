package as.instagram_home_worke.entity;

import as.instagram_home_worke.enums.Gender;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "usets_info")

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@ToString
public class UserInfo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String fullName;
    String biography;
    Gender gender;
    String image;

    @OneToOne
    User user;

    public UserInfo(String fullName, String biography, Gender gender, String image) {
        this.fullName = fullName;
        this.biography = biography;
        this.gender = gender;
        this.image = image;
    }
}
