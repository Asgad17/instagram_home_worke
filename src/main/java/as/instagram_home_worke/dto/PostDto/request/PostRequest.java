package as.instagram_home_worke.dto.PostDto.request;



import java.util.List;

public record PostRequest(String title, String description, String imageUrl, List<Long> collabsUserId) {
}
