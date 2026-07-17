package emanuela.carrubba.friday._7.services;


import emanuela.carrubba.friday._7.entities.Evento;
import emanuela.carrubba.friday._7.repository.EventoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class EventoService {
    @Autowired
    private EventoRepository eventoRepository;

    public Evento creaEvento(Evento evento) {
        // verifico perchè la capacità della location deve essere maggiore di zero
        if (evento.getCapacitaMassima() <= 0) {
            throw new RuntimeException("La location deve avere una capienza definita!");
        }

        // inizializzo i posti occupati a zero
        evento.setPostiOccupati(0);

        return eventoRepository.save(evento);
    }

    public List<Evento> trovaTutti() {
        return eventoRepository.findAll();
    }
}
