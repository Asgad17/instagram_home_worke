package as.instagram_home_worke.repository;

import as.instagram_home_worke.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepo extends JpaRepository<Post, Long> {
    @Query("select p from Post p where p.user.id in :usersId order by p.createdAt desc")
    List<Post> findAllByIdLikeDescending(List<Long> usersId);


}
