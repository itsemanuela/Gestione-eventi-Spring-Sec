package emanuela.carrubba.friday._7.controllers;

import emanuela.carrubba.friday._7.entities.Evento;
import emanuela.carrubba.friday._7.services.EventoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/eventi")
public class EventoController {

    @Autowired
    private EventoService eventoService;

    // POST http://localhost:3001/eventi
    @PostMapping
    public ResponseEntity<Evento> creaEvento(@RequestBody Evento evento) {
        return ResponseEntity.ok(eventoService.creaEvento(evento));
    }

    // GET /eventi
    @GetMapping
    public ResponseEntity<List<Evento>> getAll() {
        List<Evento> listaEventi = eventoService.trovaTutti();
        return ResponseEntity.ok(listaEventi);
    }
}