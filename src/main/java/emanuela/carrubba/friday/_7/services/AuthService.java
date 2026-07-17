package emanuela.carrubba.friday._7.services;

import emanuela.carrubba.friday._7.entities.Utente;
import emanuela.carrubba.friday._7.repository.UtenteRepository;
import emanuela.carrubba.friday._7.security.JWTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    @Autowired
    private UtenteRepository utenteRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JWTools jwtTool;

    public String autenticaUtente(String email, String password) {
        Utente utente = utenteRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Credenziali errate"));

        if (!passwordEncoder.matches(password, utente.getPassword())) {
            throw new RuntimeException("Credenziali errate");
        }

        return jwtTool.generaToken(utente);
    }
}
