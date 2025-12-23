package as.instagram_home_worke.service.impl;

import as.instagram_home_worke.config.jwt.JwtService;
import as.instagram_home_worke.dto.PostDto.response.PostResponse;
import as.instagram_home_worke.dto.SimpleResponse;
import as.instagram_home_worke.dto.userDto.request.UserRequest;
import as.instagram_home_worke.dto.userDto.request.UserUpdateRequest;
import as.instagram_home_worke.dto.userDto.response.UserProfileResponse;
import as.instagram_home_worke.dto.userDto.response.UserResponse;
import as.instagram_home_worke.dto.userInfoDto.response.UserInfoResponse;
import as.instagram_home_worke.entity.Follower;
import as.instagram_home_worke.entity.Image;
import as.instagram_home_worke.entity.User;
import as.instagram_home_worke.enums.Role;
import as.instagram_home_worke.exception.NotFoundException;
import as.instagram_home_worke.repository.FollowerRepo;
import as.instagram_home_worke.repository.UserRepo;
import as.instagram_home_worke.service.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Comparator;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepo userRepo;
    private final FollowerRepo followerRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Override
    public SimpleResponse saveUser(UserRequest userRequest) {
        if (userRepo.existsUserByEmail(userRequest.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        User user = new User();
        user.setNickname(userRequest.getNickname());
        user.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        user.setEmail(userRequest.getEmail());
        user.setPhoneNumber(String.valueOf(userRequest.getPhoneNumber()));

        user.setRole(Role.USER);

        user.setFollowers(0);
        user.setFollowing(0);
        userRepo.save(user);
        return SimpleResponse.
                builder()
                .httpStatus(HttpStatus.OK)
                .message("User saved successfully!").
                build();
    }

    @Override
    public List<UserResponse> getAllUsers() {
        List<User> users = userRepo.findAll();
        return users.stream().map(user -> {
            UserInfoResponse info = null;
            if (user.getUserInfo() != null) {
                info = new UserInfoResponse(
                        user.getUserInfo().getId(),
                        user.getUserInfo().getFullName(),
                        user.getUserInfo().getBiography(),
                        user.getUserInfo().getGender(),
                        user.getUserInfo().getImage()
                );
            }
            return new UserResponse(
                    user.getId(),
                    user.getNickname(),
                    user.getEmail(),
                    user.getPhoneNumber(),
                    info);}).toList();
    }

    @Override
    public UserResponse getById(Long Id) {
        User user = userRepo.findById(Id)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        UserInfoResponse userInfoResponse = null;

        if (user.getUserInfo() != null) {
            userInfoResponse = new UserInfoResponse(
                    user.getUserInfo().getId(),
                    user.getUserInfo().getFullName(),
                    user.getUserInfo().getBiography(),
                    user.getUserInfo().getGender(),
                    user.getUserInfo().getImage());
        }
        return new UserResponse(
                user.getId(),
                user.getNickname(),
                user.getEmail(),
                user.getPhoneNumber(),
                userInfoResponse);
    }

    @Override
    public SimpleResponse updateCurrentUser(UserUpdateRequest request) {

        User currentUser = jwtService.checkToken();

        if (request.nickname() != null && !request.nickname().isBlank()) {
            currentUser.setNickname(request.nickname());
        }

        currentUser.setPhoneNumber(request.phoneNumber());

        userRepo.save(currentUser);

        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message("Profile updated successfully")
                .build();
    }

    @Override
    public SimpleResponse deleteUser(Long Id) {
        User user = userRepo.findById(Id).orElseThrow(() ->
                new NullPointerException("User with id " + Id + " is not found!"));
        userRepo.delete(user);
        return SimpleResponse.
                builder()
                .httpStatus(HttpStatus.OK)
                .message("User successfully deleted!").
                build();
    }

    @Override
    public UserProfileResponse userProfile(Long id) {
        User user = userRepo.findById(id).orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND,
                                "User with id " + id + " not found"));

        int countSubscriptions = user.getFollower() == null ? 0
                : user.getFollower().getSubscriptions().size();

        int countSubscribers = user.getFollower() == null ? 0
                : user.getFollower().getSubscribers().size();

        List<PostResponse> postList = user.getPosts().stream().map(post -> {
                    List<String> imageUrls = post.getImages().stream()
                            .map(Image::getImageUrl)
                            .toList();

                    List<String> collabUsers = post.getCollabs().stream()
                            .map(User::getNickname)
                            .toList();

                    return PostResponse.builder()
                            .id(post.getId())
                            .title(post.getTitle())
                            .description(post.getDescription())
                            .imageUrl(String.valueOf(imageUrls))
                            .collabUsers(collabUsers)
                            .createdAt(post.getCreatedAt())
                            .build();
                })
                .sorted(Comparator.comparing(PostResponse::getCreatedAt).reversed()).toList();

        String fullName = user.getUserInfo() != null ? user.getUserInfo().getFullName() : "";

        String imageUrl = user.getUserInfo() != null ? user.getUserInfo().getImage() : null;

        return UserProfileResponse.builder()
                .username(user.getNickname())
                .fullName(fullName)
                .image(imageUrl)
                .subscribers(countSubscribers)
                .subscriptions(countSubscriptions)
                .posts(postList)
                .build();
    }

}
