package as.instagram_home_worke.api;

import as.instagram_home_worke.dto.SimpleResponse;
import as.instagram_home_worke.service.LikeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/likes")
@RequiredArgsConstructor
public class LikeApi {
    private final LikeService likeService;

    //todo Like for Post
    @PostMapping("/users/{userId}/posts/{postId}/post-like")
    public SimpleResponse addLikeToPost(@PathVariable Long userId, @PathVariable Long postId) {
        return likeService.likeForPost(userId, postId);
    }

    //todo Like for Comment
    @PostMapping("/users/{userId}/comments/{commentId}/comment-like")
    public SimpleResponse addLikeToComment(@PathVariable("userId") Long userId, @PathVariable("commentId") Long commentId) {
        return likeService.likeForComment(userId, commentId);
    }
}
