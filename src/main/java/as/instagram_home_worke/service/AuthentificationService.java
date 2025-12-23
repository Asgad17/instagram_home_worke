package as.instagram_home_worke.service;

import as.instagram_home_worke.dto.authDto.response.AuthResponse;
import as.instagram_home_worke.dto.authDto.request.SignInRequest;
import as.instagram_home_worke.dto.authDto.request.SignUpRequest;

public interface AuthentificationService {
    AuthResponse signUp(SignUpRequest signUpRequest);
    AuthResponse signIn(SignInRequest signInRequest);
}
