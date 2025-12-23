package as.instagram_home_worke.service;


import as.instagram_home_worke.dto.SimpleResponse;
import as.instagram_home_worke.dto.commentDto.request.CommentRequest;
import as.instagram_home_worke.dto.commentDto.response.CommentResponse;

import java.util.List;

public interface CommentService {
    CommentResponse saveComment(Long userId, Long postId, CommentRequest commentRequest);
    List<CommentResponse> findAllCommentsByPostId(Long postId);
    SimpleResponse deleteCommentByiD(Long commentId);
}
