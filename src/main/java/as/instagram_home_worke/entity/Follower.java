package as.instagram_home_worke.entity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Entity
@Table(name = "followers")

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@ToString
public class Follower {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @ElementCollection
    List<Long> subscribers;
    @ElementCollection
    List<Long> subscriptions;

    @OneToOne
    @JoinColumn(name = "user_id")
    User user;

    public Follower(List<Long> subscribers, List<Long> subscriptions) {
        this.subscribers = subscribers;
        this.subscriptions = subscriptions;
    }
}
