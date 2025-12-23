package as.instagram_home_worke.repository;

import as.instagram_home_worke.entity.UserInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface UserInfoRepo extends JpaRepository<UserInfo, Long> {
    Optional<UserInfo> findUserInfoByUser_Email(String userEmail);
    Optional<UserInfo> findByUserId(Long userId);
}
