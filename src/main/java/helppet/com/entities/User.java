package helppet.com.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    private String full_name;
    private String email;
    private String password;
    private String phone;
    private int cep;

    @OneToMany(mappedBy = "user")
    private Set<Notifications> notifications = new HashSet<>();

    public User(String fullName, String email, String password, String phone, int cep) {
    }
}
