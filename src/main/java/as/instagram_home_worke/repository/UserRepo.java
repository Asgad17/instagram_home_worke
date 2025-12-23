package as.instagram_home_worke.repository;

import as.instagram_home_worke.dto.userDto.response.UserResponse;
import as.instagram_home_worke.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<User, Long> {
    Optional<User> findUserByEmail(String email);

    @Query("""
            select new as.instagram_home_worke.dto.userDto.response.GetAllUserResponse
            (u.nickname, u.email) from User u""")
    List<UserResponse> getAllUsers();

    boolean existsUserByEmail(String email);

    @Query("""
             select u from User u left join u.userInfo ui where lower(u.nickname)
             like lower(concat('%', :someName, '%')) or lower(ui.fullName) like
             lower(concat('%', :someName, '%'))""")
    List<User> searchUserByUsernameOrByFullName(String someName);

    @Query("SELECT u FROM User u " +
            "LEFT JOIN FETCH u.followers " +
            "LEFT JOIN FETCH u.following " +
            "LEFT JOIN FETCH u.userInfo " +
            "WHERE u.id = :userId")
    Optional<User> findByIdWithFollowersAndInfo(@Param("userId") Long userId);
}
