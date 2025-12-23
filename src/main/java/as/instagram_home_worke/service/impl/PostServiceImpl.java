package as.instagram_home_worke.service.impl;

import as.instagram_home_worke.config.jwt.JwtService;
import as.instagram_home_worke.dto.PostDto.request.PostRequest;
import as.instagram_home_worke.dto.PostDto.request.PostUpRequest;
import as.instagram_home_worke.dto.PostDto.response.PostResponse;
import as.instagram_home_worke.dto.SimpleResponse;
import as.instagram_home_worke.entity.Image;
import as.instagram_home_worke.entity.Like;
import as.instagram_home_worke.entity.Post;
import as.instagram_home_worke.entity.User;
import as.instagram_home_worke.enums.Role;
import as.instagram_home_worke.exception.AccessIsDeniedException;
import as.instagram_home_worke.exception.BadRequestException;
import as.instagram_home_worke.exception.NotFoundException;

import as.instagram_home_worke.repository.LikeRepo;
import as.instagram_home_worke.repository.PostRepo;
import as.instagram_home_worke.repository.UserRepo;
import as.instagram_home_worke.service.PostService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;


@Service
@Transactional
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {
    private final PostRepo postRepository;
    private final JwtService jwtService;
    private final UserRepo userRepository;
    private final LikeRepo likeRepository;

    @Override
    public SimpleResponse createPost(PostRequest postRequest) {
        User currentUser = jwtService.checkToken();

        // Проверка на изображение
        if (postRequest.imageUrl() == null || postRequest.imageUrl().isBlank()) {
            throw new BadRequestException("Post must have image");
        }

        Post post = new Post();
        post.setTitle(postRequest.title());
        post.setDescription(postRequest.description());
        post.setCreatedAt(LocalDate.now());
        post.setUser(currentUser);

        // Коллабы
        if (postRequest.collabsUserId() != null && !postRequest.collabsUserId().isEmpty()) {
            List<User> collabs = userRepository.findAllById(postRequest.collabsUserId());
            post.setCollabs(collabs);
        }

        // Изображение
        Image image = new Image();
        image.setImageUrl(postRequest.imageUrl());
        image.setPost(post);
        post.setImages(new ArrayList<>()); // Инициализируем список изображений, чтобы не падало
        post.getImages().add(image);

        postRepository.save(post);

        // Ставим лайк по умолчанию
        Like like = new Like();
        like.setIsLike(false);
        like.setUser(currentUser);
        like.setPost(post);
        likeRepository.save(like);

        return SimpleResponse.builder()
                .httpStatus(HttpStatus.CREATED)
                .message("Post created successfully!")
                .build();
    }


    @Override
    public SimpleResponse updatePost(PostUpRequest postUpRequest) {
        User currentUser = jwtService.checkToken();

        // Найти пост
        Post post = postRepository.findById(postUpRequest.postId())
                .orElseThrow(() -> new NotFoundException("Post not found"));

        // Проверка, что пост принадлежит текущему пользователю
        if (!post.getUser().getId().equals(currentUser.getId())) {
            throw new AccessIsDeniedException("You are not allowed to update this post!");
        }

        // Обновляем поля
        post.setTitle(postUpRequest.title());
        post.setDescription(postUpRequest.description());

        // Можно также обновить изображение
        if (postUpRequest.imageUrl() != null && !postUpRequest.imageUrl().isBlank()) {
            if (post.getImages().isEmpty()) {
                Image image = new Image();
                image.setImageUrl(postUpRequest.imageUrl());
                image.setPost(post);
                post.getImages().add(image);
            } else {
                post.getImages().get(0).setImageUrl(postUpRequest.imageUrl());
            }
        }

        // Обновляем коллабов, если нужно
        if (postUpRequest.collabsUserId() != null && !postUpRequest.collabsUserId().isEmpty()) {
            List<User> collabs = userRepository.findAllById(postUpRequest.collabsUserId());
            post.setCollabs(collabs);
        }

        postRepository.save(post);

        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message("Post updated successfully!")
                .build();
    }

//    @Override
//    public List<PostResponse> instFeed(Long userId) {
//        //User-дин лентасыдан акыркы кирген пост биринчи чыгыш керек.
//        // Подпискасында бар user-лердин жана озунун посту.
//        User user = userRepository.findById(userId).orElseThrow(()->new NotFoundException("User not found"));
//        List<Long> subscriptionsId = new ArrayList<>();
//        //проверяем есть ли followers
//        if(user.getFollower() != null){
//            subscriptionsId.addAll(user.getFollower().getSubscriptions().stream().map(User::getId).toList());
//        }
//        subscriptionsId.add(user.getId()); //жана озунун посту
//        if(subscriptionsId.isEmpty()){ return Collections.emptyList(); }
//
//        List<Post> postList = postRepository.findAllByIdLikeDescending(subscriptionsId);
//        return postList.stream().map(p -> PostResponse.builder().id(p.getId()).title(p.getTitle()).description(p.getDescription()).nickname(p.getUser().getUsername())
//                .imageUrl(p.getImages().stream().findFirst().map(Image::getImageUrl).orElse(null)).collabUsers(p.getCollabs().stream().map(User::getUsername).toList())
//                .createdAt(p.getCreatedAt()).build()).toList();
//    }

    @Override
    public SimpleResponse deletePost(Long postId) {
        // Получаем текущего пользователя из JWT
        User currentUser = jwtService.checkToken();

        // Находим пост по ID
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new NotFoundException("Post not found"));

        // Проверяем: если текущий пользователь не владелец поста и не админ — запрет
        if (!post.getUser().getId().equals(currentUser.getId()) && currentUser.getRole() != Role.ADMIN) {
            throw new AccessIsDeniedException("You are not allowed to delete this post!");
        }

        // Удаляем пост из списка постов пользователя (чтобы синхронизировать коллекцию)
        post.getUser().getPosts().removeIf(p -> p.getId().equals(postId));

        // Удаляем сам пост
        postRepository.delete(post);

        // Возвращаем ответ
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message("Post successfully deleted")
                .build();
    }
}
