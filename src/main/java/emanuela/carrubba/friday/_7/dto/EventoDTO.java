package emanuela.carrubba.friday._7.dto;

import java.time.LocalDate;

public record EventoDTO(String titolo,
                        String descrizione,
                        LocalDate data,
                        String luogo,
                        int postiDisponibili) {
}
