package as.instagram_home_worke.repository;

import as.instagram_home_worke.entity.Like;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LikeRepo extends JpaRepository<Like, Long> {
    List<Like> findByUser_IdAndPost_Id(Long user_Id, Long post_Id);
    List<Like> findByUser_IdAndComment_Id(Long user_Id, Long comment_Id);
}
