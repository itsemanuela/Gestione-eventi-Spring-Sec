package emanuela.carrubba.friday._7.services;


import emanuela.carrubba.friday._7.dto.EventoDTO;
import emanuela.carrubba.friday._7.entities.Evento;
import emanuela.carrubba.friday._7.entities.Utente;
import emanuela.carrubba.friday._7.repository.EventoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class EventoService {
    @Autowired
    private EventoRepository eventoRepository;

    public Evento creaEvento(EventoDTO eventoDTO, Utente utente) {

        Evento nuovoEvento = new Evento();
        nuovoEvento.setTitolo(eventoDTO.titolo());
      nuovoEvento.setDescrizione(eventoDTO.descrizione());
      nuovoEvento.setData(eventoDTO.data());
      nuovoEvento.setCapacitaMassima(eventoDTO.postiDisponibili());
      nuovoEvento.setLuogo(eventoDTO.luogo());

        return eventoRepository.save(nuovoEvento);
    }

    public List<Evento> trovaTutti() {
        return eventoRepository.findAll();
    }
}
