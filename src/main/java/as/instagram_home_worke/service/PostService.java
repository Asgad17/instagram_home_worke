package as.instagram_home_worke.service;

import as.instagram_home_worke.dto.PostDto.request.PostRequest;
import as.instagram_home_worke.dto.PostDto.request.PostUpRequest;
import as.instagram_home_worke.dto.PostDto.response.PostResponse;
import as.instagram_home_worke.dto.SimpleResponse;

import java.util.List;

public interface PostService {
    SimpleResponse createPost(PostRequest postRequest);
    SimpleResponse updatePost(PostUpRequest postUpRequest);
//    List<PostResponse> instFeed(Long userId);
    SimpleResponse deletePost(Long postId);
}
