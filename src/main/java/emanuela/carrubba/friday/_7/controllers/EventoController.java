package emanuela.carrubba.friday._7.controllers;

import emanuela.carrubba.friday._7.dto.EventoDTO;
import emanuela.carrubba.friday._7.entities.Evento;
import emanuela.carrubba.friday._7.entities.Utente;
import emanuela.carrubba.friday._7.services.EventoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/eventi")
public class EventoController {

    @Autowired
    private EventoService eventoService;

    // POST http://localhost:3001/eventi
    @PostMapping("/eventi")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Evento> creaEvento(@Valid @RequestBody EventoDTO eventoDTO,
                                             @AuthenticationPrincipal Utente utenteAutenticato) {
        return new ResponseEntity<>(eventoService.creaEvento(eventoDTO, utenteAutenticato), HttpStatus.CREATED);
    }

    // GET /eventi
    @GetMapping
    public ResponseEntity<List<Evento>> getAll() {
        List<Evento> listaEventi = eventoService.trovaTutti();
        return ResponseEntity.ok(listaEventi);
    }
}