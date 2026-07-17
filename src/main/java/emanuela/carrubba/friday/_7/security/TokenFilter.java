package emanuela.carrubba.friday._7.security;

import emanuela.carrubba.friday._7.entities.Utente;
import emanuela.carrubba.friday._7.entities.exceptions.UnauthorizedException;
import emanuela.carrubba.friday._7.repository.UtenteRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class TokenFilter extends OncePerRequestFilter {

    private final JWTools jwTools;
    private final UtenteRepository utenteRepository;

    public TokenFilter(JWTools jwTools, UtenteRepository utenteRepository) {
        this.jwTools = jwTools;
        this.utenteRepository = utenteRepository;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        // verifica header Authorization
        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new UnauthorizedException("Inserire il token nell'header Authorization nel formato Bearer <token>");
        }

        // verifica token
        String accessToken = authHeader.replace("Bearer ", "");
        this.jwTools.verificaToken(accessToken);


        String email = this.jwTools.extractEmailFromToken(accessToken);
        Utente authenticatedUser = this.utenteRepository.findByEmail(email)
                .orElseThrow(() -> new UnauthorizedException("Utente non trovato"));

        Authentication authentication = new UsernamePasswordAuthenticationToken(
                authenticatedUser, null, authenticatedUser.getAuthorities());
        SecurityContextHolder.getContext().setAuthentication(authentication);

        filterChain.doFilter(request, response);
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        return new AntPathMatcher().match("/auth/**", request.getServletPath());
    }
}