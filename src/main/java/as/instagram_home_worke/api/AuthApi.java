package as.instagram_home_worke.api;

import as.instagram_home_worke.dto.authDto.response.AuthResponse;
import as.instagram_home_worke.dto.authDto.request.SignInRequest;
import as.instagram_home_worke.dto.authDto.request.SignUpRequest;
import as.instagram_home_worke.enums.Role;
import as.instagram_home_worke.service.AuthentificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthApi {
    private final AuthentificationService authentificationService;

    @PostMapping("/signIn")
    public AuthResponse signIn(@Valid @RequestBody SignInRequest signInRequest) {
        return authentificationService.signIn(signInRequest);
    }

    @PostMapping("/signUp")
    public AuthResponse signUpUser(@Valid @RequestBody SignUpRequest userSignUpRequest) {
        return authentificationService.signUp(new SignUpRequest(userSignUpRequest.nickname(),
                userSignUpRequest.email(), userSignUpRequest.password(), userSignUpRequest.phoneNumber(), Role.USER));
    }
}