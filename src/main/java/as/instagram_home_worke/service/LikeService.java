package as.instagram_home_worke.service;

import as.instagram_home_worke.dto.SimpleResponse;

public interface LikeService {
    SimpleResponse likeForPost(Long userId, Long postId);
    SimpleResponse likeForComment(Long userId, Long commentId);
}
