package as.instagram_home_worke.config.jwt;

import as.instagram_home_worke.exception.UsernameNotFoundException;
import as.instagram_home_worke.repository.UserRepo;
import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import as.instagram_home_worke.entity.User;
import as.instagram_home_worke.exception.JwtAuthenticationException;


import java.time.ZonedDateTime;

@Component
@RequiredArgsConstructor
public class JwtService {
    private final UserRepo userRepo;

    @Value("${security.secret.key}")
    private String secretKey;

    //todo create token
    public String generateToken(User user) {
        Algorithm algorithm = Algorithm.HMAC256(secretKey);
        return JWT.create()
                .withClaim("id", user.getId())
                .withClaim("email", user.getEmail())
                .withClaim("role", user.getRole()
                .toString()).withClaim("nickname", user.getNickname())
                .withIssuedAt(ZonedDateTime.now().toInstant())
                .withExpiresAt(ZonedDateTime.now().plusDays(7).toInstant())
                .sign(algorithm);
    }
    //todo check token
    public User verifyToken(String token) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(secretKey);
            JWTVerifier verifier = JWT.require(algorithm).build();
            DecodedJWT decodedJWT = verifier.verify(token);
            String email = decodedJWT.getClaim("email").asString();
            return userRepo.findUserByEmail(email).orElseThrow(() -> new
                    as.instagram_home_worke.exception.UsernameNotFoundException
                    (String.format("User with email %s not found", email)));
        }catch (JWTVerificationException e){
            throw new JwtAuthenticationException("Invalid or expired token");
        }
    }

    //todo for business-logic realization
    public User checkToken() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepo.findUserByEmail(email).orElseThrow(()->
                new UsernameNotFoundException("User with email " + email + " not found"));
    }
}