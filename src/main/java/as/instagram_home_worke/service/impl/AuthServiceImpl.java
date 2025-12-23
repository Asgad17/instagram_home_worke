package as.instagram_home_worke.service.impl;

import as.instagram_home_worke.config.jwt.JwtService;
import as.instagram_home_worke.dto.authDto.response.AuthResponse;
import as.instagram_home_worke.dto.authDto.request.SignInRequest;
import as.instagram_home_worke.dto.authDto.request.SignUpRequest;
import as.instagram_home_worke.entity.User;
import as.instagram_home_worke.enums.Role;
import as.instagram_home_worke.exception.BadCredentialsException;
import as.instagram_home_worke.repository.FollowerRepo;
import as.instagram_home_worke.repository.UserRepo;
import as.instagram_home_worke.service.AuthentificationService;
import jakarta.annotation.PostConstruct;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Transactional
@AllArgsConstructor
public class AuthServiceImpl implements AuthentificationService {
    private final UserRepo userRepo;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final FollowerRepo followerRepo;

    @Override
    public AuthResponse signUp(SignUpRequest signUpRequest) {
        if (userRepo.findUserByEmail(signUpRequest.email()).isPresent()) {
            throw new BadCredentialsException(String.format("User with email %s already exists", signUpRequest.email()));
        }
        User user = User.builder()
                .nickname(signUpRequest.nickname())
                .password(passwordEncoder.encode(signUpRequest.password()))
                .email(signUpRequest.email())
                .phoneNumber(signUpRequest.phoneNumber())
                .role(signUpRequest.role())
                .followers(0)
                .following(0)
                .build();

        User savedUser = userRepo.save(user);

        String tokenUser = jwtService.generateToken(savedUser);

        return AuthResponse.builder()
                .id(savedUser.getId())
                .token(tokenUser)
                .role(savedUser.getRole())
                .build();
    }

    @Override
    public AuthResponse signIn(SignInRequest signInRequest) {
        User user = userRepo.findUserByEmail(signInRequest.email()).orElseThrow(() -> new NullPointerException("User with email " + signInRequest.email() + " not found"));
        if(!passwordEncoder.matches(signInRequest.password(), user.getPassword())) {
            throw new BadCredentialsException(String.format("Passwords do not match"));
        }
        String token = jwtService.generateToken(user);
        return AuthResponse.builder().id(user.getId()).token(token).role(user.getRole()).build();
    }

    //init method
    @PostConstruct
    private void saveAdmin(){
        User user = new User();
        user.setNickname("admin");
        user.setPassword(passwordEncoder.encode("admin12"));
        user.setEmail("admin@gmail.com");
        user.setPhoneNumber("+996707777777");
        user.setRole(Role.ADMIN);
        if(!userRepo.existsUserByEmail(user.getEmail())){
            userRepo.save(user);
        }
    }
}
