package emanuela.carrubba.friday._7.controllers;

import emanuela.carrubba.friday._7.dto.PrenotazioneDTO;
import emanuela.carrubba.friday._7.entities.Prenotazione;
import emanuela.carrubba.friday._7.entities.Utente;
import emanuela.carrubba.friday._7.services.PrenotazioneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/prenotazioni")
public class PrenotazioneController {

    @Autowired
    private PrenotazioneService prenotazioneService;

    // POST http://localhost:3001/prenotazioni
    @PostMapping
    public ResponseEntity<Prenotazione> prenota(@RequestBody PrenotazioneDTO prenotazioneDTO,
                                                @AuthenticationPrincipal Utente utenteAutenticato) {
        return ResponseEntity.ok(prenotazioneService.prenotaEvento(prenotazioneDTO, utenteAutenticato));
    }
}