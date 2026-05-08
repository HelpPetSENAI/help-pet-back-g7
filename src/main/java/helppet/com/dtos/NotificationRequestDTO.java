package helppet.com.dtos;

import helppet.com.entities.enums.NotificationType;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
public class NotificationRequestDTO {

    private UUID userId;
    private String title;
    private String message;
    private NotificationType type;

}