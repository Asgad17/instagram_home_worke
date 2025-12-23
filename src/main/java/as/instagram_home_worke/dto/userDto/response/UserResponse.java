package as.instagram_home_worke.dto.userDto.response;

import as.instagram_home_worke.dto.userInfoDto.response.UserInfoResponse;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserResponse {
    Long id;
    String nickname;
    String email;
    String phoneNumber;
    UserInfoResponse userInfo;
}
