package emanuela.carrubba.friday._7.controllers;

import emanuela.carrubba.friday._7.dto.LoginDTO;
import emanuela.carrubba.friday._7.dto.LoginResponseDTO;
import emanuela.carrubba.friday._7.dto.UtenteDTO;
import emanuela.carrubba.friday._7.dto.UtenteResponseDTO;
import emanuela.carrubba.friday._7.entities.Utente;
import emanuela.carrubba.friday._7.services.AuthService;
import emanuela.carrubba.friday._7.services.UtenteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;
    @Autowired
    private UtenteService utenteService;
//**********************************************************************//
    //non ho mai consegnato un progetto cosi ma ho avuto tantissimi problemi e bug stackoverflow, ho perso tantissimo tempo
    // a cercare di capire i problemi che ho avutogit add
    //  /auth/register
    @PostMapping("/register")
    public ResponseEntity<UtenteResponseDTO> register(@RequestBody UtenteDTO utenteDTO) {
        Utente utenteSalvato = utenteService.salvaUtente(utenteDTO);
        UtenteResponseDTO response = new UtenteResponseDTO(
                utenteSalvato.getUsername(),
                utenteSalvato.getEmail()
        );

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // POST /auth/login
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginDTO loginDTO) {
        String token = authService.autenticaUtente(loginDTO.email(), loginDTO.password());
        return ResponseEntity.ok(token);
    }
}