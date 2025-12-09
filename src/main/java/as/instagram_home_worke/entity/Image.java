package as.instagram_home_worke.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "images")

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@ToString
public class Image {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String imageUrl;

    @ManyToOne
    @JoinColumn(name = "post_id")
    Post post;
    @OneToOne
    User user;

    public Image(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}
