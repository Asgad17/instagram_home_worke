package as.instagram_home_worke.api;


import as.instagram_home_worke.dto.PostDto.request.PostRequest;
import as.instagram_home_worke.dto.PostDto.request.PostUpRequest;
import as.instagram_home_worke.dto.PostDto.response.PostResponse;
import as.instagram_home_worke.dto.SimpleResponse;
import as.instagram_home_worke.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class PostApi {
    private final PostService postService;

    // create post ONLY for current user
    @PostMapping
    @PreAuthorize("hasRole('USER')")
    public SimpleResponse createPost(@RequestBody PostRequest postRequest) {
        return postService.createPost(postRequest);
    }

    //todo update post
    @PutMapping("/edit-post")
    public SimpleResponse updatePost(@RequestBody PostUpRequest postUpRequest) {
        return postService.updatePost(postUpRequest);
    }

//    //todo get descending feed
//    @GetMapping("/{userId}/feeds")
//    public List<PostResponse> getPosts(@PathVariable Long userId) {
//        return postService.instFeed(userId);
//    }

    //todo delete post
    @DeleteMapping("/remove-post")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public SimpleResponse removePost(@RequestParam Long postId) {
        return postService.deletePost(postId);
    }
}
