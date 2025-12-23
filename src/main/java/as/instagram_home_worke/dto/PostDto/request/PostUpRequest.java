package as.instagram_home_worke.dto.PostDto.request;

import java.util.List;

public record PostUpRequest (Long postId, String title, String description, String imageUrl, List<Long> collabsUserId) {
}
