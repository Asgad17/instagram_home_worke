package as.instagram_home_worke.service.impl;


import as.instagram_home_worke.config.jwt.JwtService;
import as.instagram_home_worke.dto.SimpleResponse;
import as.instagram_home_worke.entity.Comment;
import as.instagram_home_worke.entity.Like;
import as.instagram_home_worke.entity.Post;
import as.instagram_home_worke.entity.User;
import as.instagram_home_worke.exception.BadCredentialsException;
import as.instagram_home_worke.exception.NoSuchElementException;
import as.instagram_home_worke.exception.NotFoundException;
import as.instagram_home_worke.repository.CommentRepo;
import as.instagram_home_worke.repository.LikeRepo;
import as.instagram_home_worke.repository.PostRepo;
import as.instagram_home_worke.repository.UserRepo;
import as.instagram_home_worke.service.LikeService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class LikeServiceImpl implements LikeService {
    private final LikeRepo likeRepo;
    private final PostRepo postRepo;
    private final UserRepo userRepo;
    private final JwtService jwtService;
    private final CommentRepo commentRepo;

    @Override
    public SimpleResponse likeForPost(Long userId, Long postId) {
        User currentUser = jwtService.checkToken();
        if(!currentUser.getId().equals(userId)){
            //throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You are not allowed to like this post");
            //throw new AccessIsDeniedException("You can't like to another user!");
            throw new BadCredentialsException("You are not allowed to like this post!");
        }
        //User user = userRepository.findById(userId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "user not found"));
        Post post = postRepo.findById(postId).orElseThrow(() -> new NotFoundException("post not found"));
        List<Like> likeList = likeRepo.findByUser_IdAndPost_Id(userId, postId); //search Like of this Post
        if(!likeList.isEmpty()){
            likeRepo.deleteAll(likeList);
            return SimpleResponse.builder().httpStatus(HttpStatus.OK).message("Like is removed").build();
        }
        Like like = new Like();
        like.setUser(currentUser);
        like.setPost(post);
        like.setIsLike(true);
        likeRepo.save(like);
        return SimpleResponse.builder().httpStatus(HttpStatus.OK).message("Like is added").build();
    }

    @Override
    public SimpleResponse likeForComment(Long userId, Long commentId) {
        User currentUser = jwtService.checkToken();
        if(!currentUser.getId().equals(userId)){
            //throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You are not allowed to like this comment");
            throw new BadCredentialsException("You are not allowed to like this post!");
        }
        //User user = userRepository.findById(userId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "user not found"));
        Comment comment = commentRepo.findById(commentId).orElseThrow(() -> new NoSuchElementException("comment not found"));
        List<Like> likeList = likeRepo.findByUser_IdAndComment_Id(userId, commentId); //search Like of this Comment
        if(!likeList.isEmpty()){
            likeRepo.deleteAll(likeList);
            return SimpleResponse.builder().httpStatus(HttpStatus.OK).message("Like is removed").build();
        }
        Like like = new Like();
        like.setUser(currentUser);
        like.setComment(comment);
        like.setIsLike(true);
        likeRepo.save(like);
        return SimpleResponse.builder().httpStatus(HttpStatus.OK).message("Like is added").build();
    }
}

