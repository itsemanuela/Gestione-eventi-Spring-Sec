package emanuela.carrubba.friday._7.security;

import emanuela.carrubba.friday._7.entities.Utente;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JWTools {
    private final String secret;

    public JWTools(@Value("${jwt.secret}") String secret) {
        this.secret = secret;
    }

    public String generaToken(Utente utente) {
        //emissione del token con build lo costruisco
    return Jwts.builder().issuedAt(new Date(System.currentTimeMillis()))
            //scadenza del token
            .expiration(new Date((System.currentTimeMillis() + 1000 * 60 * 60 * 24)))
            //proprietario del token
            .subject(String.valueOf(utente.getId()))
            //firma del token con il mio segreto
            .signWith(Keys.hmacShaKeyFor(secret.getBytes())).compact();
    }

    //metodo di verifica del token
    public void verificaToken(String token){
        try{
        //con parse leggo il token
        Jwts.parser().verifyWith(Keys.hmacShaKeyFor(secret.getBytes())).build().parse(token);}
        catch (Exception e){
            System.out.println("Token invalido");
        }
        // se il token non è giusto lancio eccezione

    }
}
