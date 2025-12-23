package as.instagram_home_worke.service;

import as.instagram_home_worke.dto.SimpleResponse;
import as.instagram_home_worke.dto.userDto.request.UserRequest;
import as.instagram_home_worke.dto.userDto.request.UserUpdateRequest;
import as.instagram_home_worke.dto.userDto.response.UserProfileResponse;
import as.instagram_home_worke.dto.userDto.response.UserResponse;
import as.instagram_home_worke.entity.User;

import java.util.List;

public interface UserService {
    SimpleResponse saveUser(UserRequest userRequest);
    List<UserResponse> getAllUsers();
    UserResponse getById(Long Id);
    SimpleResponse updateCurrentUser(UserUpdateRequest userUpdateRequest);
    SimpleResponse deleteUser(Long Id);

    UserProfileResponse userProfile(Long id);
}
