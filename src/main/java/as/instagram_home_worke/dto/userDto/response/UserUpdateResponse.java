package as.instagram_home_worke.dto.userDto.response;

import lombok.Builder;
import org.springframework.http.HttpStatus;

@Builder
public record UserUpdateResponse(
        HttpStatus status,
        String message,
        String token) {
}
