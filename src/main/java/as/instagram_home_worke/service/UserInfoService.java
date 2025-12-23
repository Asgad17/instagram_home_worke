package as.instagram_home_worke.service;

import as.instagram_home_worke.dto.SimpleResponse;
import as.instagram_home_worke.dto.userInfoDto.request.UserInfoRequest;
import as.instagram_home_worke.dto.userInfoDto.response.UserInfoResponse;
import as.instagram_home_worke.entity.UserInfo;

import java.util.List;

public interface UserInfoService {
    SimpleResponse saveUserInfo(UserInfoRequest UserInfoRequest);
    List<UserInfoResponse> getAllUsersInfo();
    UserInfoResponse getById(Long id);
    SimpleResponse updateMyUserInfo(UserInfoRequest userInfoRequest);
    SimpleResponse deleteUserById(Long id);

    SimpleResponse addUserInfoToUser(Long userId, UserInfoRequest userInfoRequest);
    SimpleResponse changeImage(Long userId, UserInfoRequest userInfoRequest);
    SimpleResponse deleteImage(Long userId);
}
