package helppet.com.dtos;

import helppet.com.entities.Type;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class NotificationsRequestDTO {
    private String title;
    private String message;
    private Type type;
    private boolean is_read;
    private LocalDate created_at;
}
