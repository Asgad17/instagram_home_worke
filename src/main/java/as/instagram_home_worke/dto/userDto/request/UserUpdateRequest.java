package as.instagram_home_worke.dto.userDto.request;


import as.instagram_home_worke.validation.validator.PhoneNumberAnnValid;
import jakarta.validation.constraints.NotNull;

public record UserUpdateRequest(String nickname, @NotNull @PhoneNumberAnnValid String phoneNumber) {
}
