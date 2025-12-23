package as.instagram_home_worke.dto.exceptionDto;

import lombok.Builder;
import org.springframework.http.HttpStatus;

@Builder
public record ExceptionResponse(HttpStatus status, String message, String exceptionName) {
}
