package as.instagram_home_worke.entity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "followers")

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Follower {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @ElementCollection
    @CollectionTable(name = "follower_subscribers", joinColumns = @JoinColumn(name = "follower_id"))
    @Column(name = "subscriber_id")
    List<Long> subscribers = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "follower_subscriptions", joinColumns = @JoinColumn(name = "follower_id"))
    @Column(name = "subscription_id")
    List<Long> subscriptions = new ArrayList<>();

    @OneToOne(cascade = {CascadeType.DETACH, CascadeType.MERGE, CascadeType.REFRESH})
    @JoinColumn(name = "user_id")
    User user;
}
