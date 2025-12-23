package as.instagram_home_worke.dto.authDto.response;

import as.instagram_home_worke.enums.Role;
import lombok.Builder;

@Builder
public record AuthResponse(
        Long id,
        String token,
        Role role
) {
}
