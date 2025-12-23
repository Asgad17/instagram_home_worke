package as.instagram_home_worke.api;

import as.instagram_home_worke.dto.SimpleResponse;
import as.instagram_home_worke.dto.userDto.request.UserRequest;
import as.instagram_home_worke.dto.userDto.request.UserUpdateRequest;
import as.instagram_home_worke.dto.userDto.response.UserProfileResponse;
import as.instagram_home_worke.dto.userDto.response.UserResponse;
import as.instagram_home_worke.dto.userInfoDto.request.UserInfoRequest;
import as.instagram_home_worke.entity.User;
import as.instagram_home_worke.service.UserInfoService;
import as.instagram_home_worke.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/users")
@RequiredArgsConstructor
public class UserApi {

    private final UserService userService;
    private final UserInfoService userInfoService;

//    @PostMapping("/auth/login")
//    public SimpleResponse saveUser(@RequestBody UserRequest userRequest) {
//        return userService.saveUser(userRequest);
//    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<UserResponse> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public UserResponse getByUserId(@PathVariable Long id) {
        return userService.getById(id);
    }

    @PutMapping("/me")
    @PreAuthorize("hasRole('USER')")
    public SimpleResponse updateMyProfile(@RequestBody UserUpdateRequest request) {
        return userService.updateCurrentUser(request);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public SimpleResponse deleteUser(@PathVariable Long id) {
        return userService.deleteUser(id);
    }

    @PostMapping("/{userId}/info")
    @PreAuthorize("hasRole('USER')")
    public SimpleResponse addUserInfo(@PathVariable Long userId,
                                      @RequestBody UserInfoRequest userInfoRequest) {
        return userInfoService.addUserInfoToUser(userId, userInfoRequest);
    }

    @GetMapping("/{id}/user-profile")
    public UserProfileResponse getProfile(@PathVariable Long id){
        return userService.userProfile(id);
    }
}
