package emanuela.carrubba.friday._7.controllers;

import emanuela.carrubba.friday._7.dto.LoginDTO;
import emanuela.carrubba.friday._7.entities.Utente;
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
    private UtenteService utenteService;

    //  /auth/register
    @PostMapping("/register")
    public ResponseEntity<Utente> register(@RequestBody Utente utente) {
        return new ResponseEntity<>(utenteService.salvaUtente(utente), HttpStatus.CREATED);
    }

    // POST /auth/login
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginDTO loginDto) {
        String token = utenteService.autenticaEGeneraToken(loginDto);
        return ResponseEntity.ok(token);
    }
}