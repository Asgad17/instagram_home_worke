package as.instagram_home_worke.service.impl;

import as.instagram_home_worke.config.jwt.JwtService;
import as.instagram_home_worke.dto.SimpleResponse;
import as.instagram_home_worke.dto.commentDto.request.CommentRequest;
import as.instagram_home_worke.dto.commentDto.response.CommentResponse;
import as.instagram_home_worke.entity.Comment;
import as.instagram_home_worke.entity.Like;
import as.instagram_home_worke.entity.Post;
import as.instagram_home_worke.entity.User;
import as.instagram_home_worke.enums.Role;
import as.instagram_home_worke.exception.AccessIsDeniedException;
import as.instagram_home_worke.exception.BadRequestException;
import as.instagram_home_worke.exception.NoSuchElementException;
import as.instagram_home_worke.exception.NotFoundException;
import as.instagram_home_worke.repository.CommentRepo;
import as.instagram_home_worke.repository.LikeRepo;
import as.instagram_home_worke.repository.PostRepo;
import as.instagram_home_worke.repository.UserRepo;
import as.instagram_home_worke.service.CommentService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {
    private final CommentRepo commentRepo;
    private final PostRepo postRepo;
    private final UserRepo userRepo;
    private final LikeRepo likeRepo;
    private final JwtService jwtService;

    @Override
    public CommentResponse saveComment(Long userId, Long postId, CommentRequest commentRequest) {
        User currentUser = jwtService.checkToken();
        if(!currentUser.getId().equals(userId)){
            //throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "You can't to comment for this user");
            throw new BadRequestException("You can't to comment for this user");
        }
        //User user = userRepository.findById(userId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        Post post = postRepo.findById(postId).orElseThrow(() -> new NoSuchElementException("Post not found"));
        Comment comment = new Comment();
        comment.setComment(commentRequest.getComment());
        comment.setCreatedAt(LocalDate.now());
        comment.setUser(currentUser);
        comment.setPost(post);
        commentRepo.save(comment);
        //лайк кошо тузулсун. Бирок лайктын саны 0 болуп турсун.
        Like like = new Like();
        like.setUser(currentUser);
        like.setPost(post);
        like.setComment(comment);
        like.setIsLike(false);
        comment.getLikes().add(like); //add LIKE to collection of comment
        likeRepo.save(like);
        long countLike = comment.getLikes().stream().filter(Like::getIsLike).count();
        return CommentResponse.builder().comment(comment.getComment()).username(comment.getUser().getUsername()).postTitle(comment.getPost().getTitle())
                .likeCount((int)countLike).createdAt(comment.getCreatedAt()).build();
    }

    @Override
    public List<CommentResponse> findAllCommentsByPostId(Long postId) {
        Post post = postRepo.findById(postId).orElseThrow(() -> new NoSuchElementException("Post not found"));
        List<Comment> comments = commentRepo.findAllByPostId(postId);
        if(comments.isEmpty()) {
            //throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "comment is not found");
            throw new NotFoundException("comment is not found");
        }
        //long countLike = likeRepository.findAll().stream().filter(Like::isLike).count();
        List<CommentResponse> list = comments.stream().map(c -> {
            long countLike = likeRepo.findAll().stream().filter(Like::getIsLike).count();
            return CommentResponse.builder().comment(c.getComment())
                    .username(c.getUser().getUsername()).postTitle(c.getPost().getTitle()).likeCount((int) countLike).createdAt(c.getCreatedAt()).build();
        }).toList();
        return list;
    }

    @Override
    public SimpleResponse deleteCommentByiD(Long commentId) {
        User currentUser = jwtService.checkToken();
        Comment comment = commentRepo.findById(commentId).orElseThrow(() -> new NoSuchElementException("Comment not found"));
        if(!comment.getUser().getId().equals(currentUser.getId()) && currentUser.getRole() != Role.ADMIN){
            //throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You are not allowed to delete this comment");
            throw new AccessIsDeniedException("You are not allowed to delete this comment");
        }
        commentRepo.deleteById(commentId);
        return SimpleResponse.builder().httpStatus(HttpStatus.OK).message("comment is removed").build();
    }
}
