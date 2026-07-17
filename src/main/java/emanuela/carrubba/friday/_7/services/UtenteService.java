package emanuela.carrubba.friday._7.services;

import emanuela.carrubba.friday._7.dto.LoginDTO;
import emanuela.carrubba.friday._7.dto.UtenteDTO;
import emanuela.carrubba.friday._7.entities.Ruolo;
import emanuela.carrubba.friday._7.entities.Utente;
import emanuela.carrubba.friday._7.repository.UtenteRepository;
import emanuela.carrubba.friday._7.security.JWTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UtenteService {

    @Autowired
    private UtenteRepository utenteRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JWTools jwTools;

    // metodo per registrare un nuovo utente
    public Utente salvaUtente(UtenteDTO utenteDTO) {

        if (utenteRepository.findByEmail(utenteDTO.email()).isPresent()) {
            throw new RuntimeException("Email già registrata!");
        }

        Utente nuovoUtente = new Utente();
        nuovoUtente.setUsername(utenteDTO.username());
        nuovoUtente.setEmail(utenteDTO.email());
        nuovoUtente.setPassword(passwordEncoder.encode(utenteDTO.password()));

        nuovoUtente.setRuolo(Ruolo.PARTECIPANTE);

        return utenteRepository.save(nuovoUtente);
    }


    public String autenticaEGeneraToken(LoginDTO loginDto) {
        // authenticationManager verifico email e password (con bcrypt)
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginDto.email(), loginDto.password())
        );
//recupero utente dal db
        Utente utente = utenteRepository.findByEmail(loginDto.email())
                .orElseThrow(() -> new RuntimeException("Utente non trovato"));
        // se l'autenticazione ha successo, genero il token
        return jwTools.generaToken(utente);
    }

    // metodo per trovare un utente tramite il suo ID
    public Utente trovaPerId(Long id) {
        return utenteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utente non trovato con ID: " + id));
    }
}
