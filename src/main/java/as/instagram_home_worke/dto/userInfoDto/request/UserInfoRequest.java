package as.instagram_home_worke.dto.userInfoDto.request;

import as.instagram_home_worke.enums.Gender;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserInfoRequest {
    String fullName;
    String biography;
    @Enumerated(EnumType.STRING)
    Gender gender;
    String image;
}
