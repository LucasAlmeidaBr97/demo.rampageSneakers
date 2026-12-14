package br.com.rampageSneakers.demo.rampageSneakers.config;

import java.time.LocalDateTime;
import java.time.ZoneOffset;

import org.springframework.stereotype.Service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;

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

    public String retrieveUserToken(String token){
        try {
            Algorithm algorithm = Algorithm.HMAC256("1234"); //Definindo a chave utilizada para conferir a autenticidade do token. Segredo é "1234".
            return JWT.require(algorithm) //Verificar um JWT utilizando esse algoritmo e essa chave secreta
                .withIssuer("Rampage Sneakers") // Verificando quem emitiu o token.
                .build() // Prepara o verificador.
                .verify(token) //Recebe o token e verifica se: A assinatura é válida; O token foi emitido pelo emissor esperado; O token não está expirado;
                .getSubject(); // Identifica quem é o sujeito do token
        } catch (JWTVerificationException e) {
            throw new RuntimeException("Token incorreto");
        }
    }

}
