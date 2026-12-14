package br.com.rampageSneakers.demo.rampageSneakers.config;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import br.com.rampageSneakers.demo.rampageSneakers.user.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class Filter extends OncePerRequestFilter {

    private final TokenService tokenService;
    private final UserRepository userRepository;

    @Override // Recebe todas as requisições HTTP antes mesmo do controller
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        String token = retrieveToken(request); // Busca Token na requisição e salva
        if (token != null) {
            var userLogin = tokenService.retrieveUserToken(token); // Compara os tokens
            var user = userRepository.findByLogin(userLogin);// Busca o login do usuário
            var authenticator = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
        SecurityContextHolder.getContext().setAuthentication(authenticator);

        }

        
        filterChain.doFilter(request, response);
    }
    // HttpServletRequest request: é a requisição que chegou;
    // HttpServletResponse response: é a resposta que sua aplicação vai devolver.
    // FilterChain filterChain: é o caminho que a requisição precisa percorrer pelos
    // próximos filtros até chegar ao destino.

    private String retrieveToken(HttpServletRequest request) { // Buscando Token
        var authorization = request.getHeader("Authorization"); // Você está procurando o cabeçalho HTTP chamado
                                                                // Authorization.
        if (authorization != null) {
            return authorization.replace("Bearer ", ""); // Transforma a informação do Header em um simples Token
        }
        return null;
    }
}
