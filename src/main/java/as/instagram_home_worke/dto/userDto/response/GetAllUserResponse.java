package as.instagram_home_worke.dto.userDto.response;

import lombok.Builder;

@Builder
public record GetAllUserResponse(
        String username,
        String email) {
}
