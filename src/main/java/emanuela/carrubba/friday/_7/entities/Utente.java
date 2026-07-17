package emanuela.carrubba.friday._7.entities;


import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;


@Entity
@Table(name = "utenti")
@Getter
@Setter
@NoArgsConstructor

public class Utente implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Il nome utente è obbligatorio")
    private String username;

    @Email(message = "L'email non è valida")
    @NotBlank(message = "L'email è obbligatoria")
    @Column(unique = true)
    private String email;

    @NotBlank(message = "La password è obbligatoria")
    private String password;

    @Enumerated(EnumType.STRING)
    private Ruolo ruolo; // Enum



    public Utente(String username, String email, String password, Ruolo ruolo) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.ruolo = ruolo;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(ruolo.toString()));
    }

    @Override
    public String getUsername() {
        return this.email;
    }


}

