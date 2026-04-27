package helppet.com.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
public class UserResponseDTO {
    private UUID id;
    private String full_name;
    private String email;
    private String phone;
    private int cep;
}
