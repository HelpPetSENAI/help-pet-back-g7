package helppet.com.services;

import helppet.com.dtos.NotificationRequestDTO;
import helppet.com.entities.Notification;
import helppet.com.repositories.NotificationRepository;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final SimpMessagingTemplate messagingTemplate;

    public NotificationService(NotificationRepository notificationRepository, SimpMessagingTemplate messagingTemplate) {
        this.notificationRepository = notificationRepository;
        this.messagingTemplate = messagingTemplate;
    }

    public Notification createNotification(NotificationRequestDTO request) {

        Notification notification = new Notification();
        notification.setUserId(request.getUserId());
        notification.setTitle(request.getTitle());
        notification.setMessage(request.getMessage());
        notification.setType(request.getType());

        //data de agora e define como não lida
        notification.setCreationDate(LocalDateTime.now());
        notification.setViewed(false);

        Notification savedNotification = notificationRepository.save(notification);

        messagingTemplate.convertAndSend(
                "/topic/user/" + request.getUserId() + "/alerts",
                savedNotification
        );

        return savedNotification;
    }

    public List<Notification> getUnreadNotifications(UUID userId) {
        return notificationRepository.findByUserIdAndViewedFalse(userId);
    }
    public List<Notification> getAll() {
        return notificationRepository.findAll();
    }

    public Notification markAsRead(UUID idNotification) {

        Notification notification = notificationRepository.findById(idNotification)
                .orElseThrow(() -> new RuntimeException("Notificação não encontrada no sistema"));

        notification.setViewed(true);
        notification.setViewDate(LocalDateTime.now());

        return notificationRepository.save(notification);
    }
}