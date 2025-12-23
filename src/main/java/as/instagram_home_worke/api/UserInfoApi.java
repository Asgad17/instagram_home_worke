package as.instagram_home_worke.api;

import as.instagram_home_worke.dto.SimpleResponse;

import as.instagram_home_worke.dto.imageDto.AvatarRequest;
import as.instagram_home_worke.dto.userInfoDto.request.UserInfoRequest;
import as.instagram_home_worke.dto.userInfoDto.response.UserInfoResponse;
import as.instagram_home_worke.entity.UserInfo;
import as.instagram_home_worke.service.UserInfoService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/user-info")
public class UserInfoApi {

    private final UserInfoService userInfoService;

//    @PostMapping
//    public SimpleResponse saveUserInfo(@RequestBody UserInfoRequest UserInfoRequest) {
//        return userInfoService.saveUserInfo(UserInfoRequest);
//    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<UserInfoResponse> getAllUserInfo() {
        return userInfoService.getAllUsersInfo();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public UserInfoResponse getUserInfo(@PathVariable Long id) {
        return userInfoService.getById(id);
    }

    @PutMapping("/me/info")
    @PreAuthorize("hasRole('USER')")
    public SimpleResponse updateMyUserInfo(
            @RequestBody UserInfoRequest userInfoRequest) {
        return userInfoService.updateMyUserInfo(userInfoRequest);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public SimpleResponse deleteUserInfo(@PathVariable Long id) {
        return userInfoService.deleteUserById(id);
    }
//    //todo change user's image
//    @PutMapping("/{userId}/change-av")
//    public SimpleResponse updateUserImage(@PathVariable Long userId, @RequestBody AvatarRequest image) {
//        return userInfoService.changeImage(userId, image);
//    }

    //todo delete user's avatar
    @DeleteMapping("/{userId}/delete-image")
    @PreAuthorize("hasRole('USER')")
    public SimpleResponse deleteImageUserInfo(@PathVariable Long userId) {
        return userInfoService.deleteImage(userId);
    }


}
