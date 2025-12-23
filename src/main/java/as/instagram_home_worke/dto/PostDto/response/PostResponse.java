package as.instagram_home_worke.dto.PostDto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PostResponse {
    Long id;
    String title;
    String description;
    String nickname;
    String imageUrl;
    LocalDate createdAt;
    List<String> collabUsers;
}
