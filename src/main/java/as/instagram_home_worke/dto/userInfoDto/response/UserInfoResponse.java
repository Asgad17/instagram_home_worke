package as.instagram_home_worke.dto.userInfoDto.response;

import as.instagram_home_worke.enums.Gender;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserInfoResponse {
    Long id;
    String fullName;
    String biography;
    Gender gender;
    String image;
}
