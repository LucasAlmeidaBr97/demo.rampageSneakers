package br.com.rampageSneakers.demo.rampageSneakers.config;

import java.time.LocalDateTime;
import java.time.ZoneOffset;

import org.springframework.stereotype.Service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;

import br.com.rampageSneakers.demo.rampageSneakers.user.User;

@Service
public class TokenService {

    public String createToken(User user) {
        try {
            Algorithm algorithm = Algorithm.HMAC256("1234");
            LocalDateTime expirationDate = LocalDateTime.now().plusHours(2);
            return JWT.create()
                    .withIssuer("Rampage Sneakers")
                    .withSubject(user.getLogin())
                    .withExpiresAt(expirationDate.toInstant(ZoneOffset.of("-03:00")))
                    .sign(algorithm);
        } catch (JWTCreationException e) {
            throw new RuntimeException("Erro ao criar token", e);
        }
    }

}
