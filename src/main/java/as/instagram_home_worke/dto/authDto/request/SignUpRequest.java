package as.instagram_home_worke.dto.authDto.request;

import as.instagram_home_worke.enums.Role;

public record SignUpRequest (
        String nickname,
        String email,
        String password,
        String phoneNumber,
        Role role) {
}
