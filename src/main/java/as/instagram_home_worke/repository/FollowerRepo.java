package as.instagram_home_worke.repository;

import as.instagram_home_worke.dto.followerDto.response.FollowerUserResponse;
import as.instagram_home_worke.entity.Follower;
import as.instagram_home_worke.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FollowerRepo extends JpaRepository<Follower, Long> {
    Optional<Follower> findByUser_Id(Long userId);

    // Получить список ID подписчиков
    @Query("select f.subscribers from Follower f where f.user.id = :userId")
    List<Long> findSubscriberIds(Long userId);

    // Получить список ID подписок
    @Query("select f.subscriptions from Follower f where f.user.id = :userId")
    List<Long> findSubscriptionIds(Long userId);

    List<User> findAllByIdIn(List<Long> ids);
}
