package as.instagram_home_worke.service.impl;


import as.instagram_home_worke.config.jwt.JwtService;
import as.instagram_home_worke.dto.SimpleResponse;
import as.instagram_home_worke.dto.userInfoDto.request.UserInfoRequest;
import as.instagram_home_worke.dto.userInfoDto.response.UserInfoResponse;
import as.instagram_home_worke.entity.User;
import as.instagram_home_worke.entity.UserInfo;
import as.instagram_home_worke.repository.UserInfoRepo;
import as.instagram_home_worke.repository.UserRepo;
import as.instagram_home_worke.service.UserInfoService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class UserInfoServiceImpl  implements UserInfoService {

    private final UserInfoRepo userInfoRepo;
    private final UserRepo userRepo;
    private final JwtService jwtService;

    @Override
    public SimpleResponse saveUserInfo(UserInfoRequest UserInfoRequest) {
        UserInfo userInfo = new UserInfo();
        userInfo.setFullName(UserInfoRequest.getFullName());
        userInfo.setBiography(UserInfoRequest.getBiography());
        userInfo.setGender(UserInfoRequest.getGender());
        userInfo.setImage(UserInfoRequest.getImage());
        userInfoRepo.save(userInfo);
        return SimpleResponse.
                builder()
                .httpStatus(HttpStatus.OK)
                .message("User saved successfully!").
                build();
    }

    @Override
    public List<UserInfoResponse> getAllUsersInfo() {
        return userInfoRepo.findAll().stream().map(this::mapToResponse).toList();
    }

    @Override
    public UserInfoResponse getById(Long id) {
        UserInfo userInfo = userInfoRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("UserInfo not found"));
        return mapToResponse(userInfo);
    }

    @Override
    public SimpleResponse updateMyUserInfo(UserInfoRequest userInfoRequest) {

        User currentUser = jwtService.checkToken();

        UserInfo userInfo = userInfoRepo.findByUserId(currentUser.getId())
                .orElseGet(() -> {
                    UserInfo newInfo = new UserInfo();
                    newInfo.setUser(currentUser);
                    return newInfo;
                });

        if (userInfoRequest.getFullName() != null) {
            userInfo.setFullName(userInfoRequest.getFullName());
        }

        if (userInfoRequest.getBiography() != null) {
            userInfo.setBiography(userInfoRequest.getBiography());
        }

        if (userInfoRequest.getGender() != null) {
            userInfo.setGender(userInfoRequest.getGender());
        }

        if (userInfoRequest.getImage() != null) {
            userInfo.setImage(userInfoRequest.getImage());
        }

        userInfoRepo.save(userInfo);

        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message("User information successfully updated!")
                .build();
    }

    @Override
    public SimpleResponse deleteUserById(Long id) {
        UserInfo oldUserInfo = userInfoRepo.findById(id).orElseThrow(() -> new
                RuntimeException("User information with id " + id + " is not found!"));
        userInfoRepo.delete(oldUserInfo);
        return SimpleResponse.
                builder()
                .httpStatus(HttpStatus.OK)
                .message("User information successfully deleted!").
                build();
    }

    @Override
    public SimpleResponse addUserInfoToUser(Long userId, UserInfoRequest userInfoRequest) {
        User user = userRepo.findById(userId)
                .orElseThrow(() ->
                        new NullPointerException("User with id " + userId + " is not found!"));
        UserInfo userInfo = UserInfo.builder()
                .fullName(userInfoRequest.getFullName())
                .biography(userInfoRequest.getBiography())
                .gender(userInfoRequest.getGender())
                .image(userInfoRequest.getImage())
                .user(user)
                .build();
        user.setUserInfo(userInfo);
        userRepo.save(user);
        return SimpleResponse.
                builder()
                .httpStatus(HttpStatus.OK)
                .message("User information added successfully!").
                build();
    }

    @Override
    public SimpleResponse changeImage(Long userId, UserInfoRequest userInfoRequest) {
        User currentUser = jwtService.checkToken();
        if(!currentUser.getId().equals(userId)){
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You can't update another user-info");
        }
        UserInfo userInfo = currentUser.getUserInfo();
        if(userInfo.getImage() == null){
            userInfo = new UserInfo();
            userInfo.setImage(userInfoRequest.getImage());
            currentUser.setUserInfo(userInfo);
            return SimpleResponse.builder().httpStatus(HttpStatus.OK).message("user's image is added").build();
        }
        userInfo.setImage(userInfoRequest.getImage());
        userInfoRepo.save(userInfo);
        return SimpleResponse.builder().httpStatus(HttpStatus.OK).message("user's avatar is changed").build();
    }

    @Override
    public SimpleResponse deleteImage(Long userId) {
        User currentUser = jwtService.checkToken();
        if(!currentUser.getId().equals(userId)){
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You can't delete another user-info");
        }
        UserInfo userInfo = currentUser.getUserInfo();
        if(userInfo == null || userInfo.getImage() == null || userInfo.getImage().isBlank()){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "user's image is empty");
        }
        userInfo.setImage(null);
        userInfoRepo.save(userInfo);
        return SimpleResponse.builder().httpStatus(HttpStatus.OK).message("user's avatar is deleted").build();
    }


    // --- маппер ---
    private UserInfoResponse mapToResponse(UserInfo userInfo) {
        return new UserInfoResponse(
                userInfo.getId(),
                userInfo.getFullName(),
                userInfo.getBiography(),
                userInfo.getGender(),
                userInfo.getImage());
    }
}
