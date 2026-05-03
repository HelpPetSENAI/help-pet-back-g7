package helppet.com.entities;

import helppet.com.entities.enums.NotificationType;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "tb_notifications")
@Getter
@Setter
@NoArgsConstructor

public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID idNotification;
    private UUID userId;
    private String title;

    @Column(columnDefinition = "TEXT")
    private String message;

    private LocalDateTime creationDate;
    private LocalDateTime viewDate;
    private boolean viewed;

    @Enumerated(EnumType.STRING)
    private NotificationType type;

}
