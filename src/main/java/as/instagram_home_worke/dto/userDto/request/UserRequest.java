package as.instagram_home_worke.dto.userDto.request;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserRequest {
    String nickname;
    String password;
    String email;
    String phoneNumber;
}
