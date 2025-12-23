package as.instagram_home_worke.dto.commentDto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CommentResponse {
    Long id;
    String comment;
    String username;
    String postTitle;
    LocalDate createdAt;
    int likeCount;
}
