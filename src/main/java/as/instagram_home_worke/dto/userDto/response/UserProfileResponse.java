package as.instagram_home_worke.dto.userDto.response;

import as.instagram_home_worke.dto.PostDto.response.PostResponse;
import lombok.Builder;

import java.util.List;

@Builder
public record UserProfileResponse(
        String username,
        String fullName,
        String image,
        int subscribers,
        int subscriptions,
        List<PostResponse> posts) {
}
