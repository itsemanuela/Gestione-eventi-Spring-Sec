package emanuela.carrubba.friday._7.services;

import emanuela.carrubba.friday._7.dto.PrenotazioneDTO;
import emanuela.carrubba.friday._7.entities.Evento;
import emanuela.carrubba.friday._7.entities.Prenotazione;
import emanuela.carrubba.friday._7.entities.Utente;
import emanuela.carrubba.friday._7.repository.EventoRepository;
import emanuela.carrubba.friday._7.repository.PrenotazioneRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PrenotazioneService {
    @Autowired
    private PrenotazioneRepository prenotazioneRepository;
    @Autowired
    private EventoRepository eventoRepository;

    public Prenotazione prenotaEvento(PrenotazioneDTO prenotazioneDTO, Utente utenteAutenticato) {
        Evento evento = eventoRepository.findById(prenotazioneDTO.evento_id())
                .orElseThrow(() -> new RuntimeException("Evento non trovato"));

        if (evento.getPostiDisponibili() <= 0) {
            throw new RuntimeException("Tutto esaurito! La location ha raggiunto la capienza massima.");
        }

        evento.setPostiOccupati(evento.getPostiOccupati() + 1);
        eventoRepository.save(evento);

        Prenotazione prenotazione = new Prenotazione(utenteAutenticato, evento);
        return prenotazioneRepository.save(prenotazione);
    }
}