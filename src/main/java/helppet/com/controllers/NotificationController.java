package helppet.com.controllers;

import helppet.com.dtos.NotificationRequestDTO;
import helppet.com.services.NotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("notifications")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping("create")
    public ResponseEntity<?> create(@RequestBody NotificationRequestDTO request) {
        return ResponseEntity.ok(notificationService.createNotification(request));
    }

    @GetMapping("unread/{userId}")
    public ResponseEntity<?> getUnread(@PathVariable UUID userId) {
        return ResponseEntity.ok(notificationService.getUnreadNotifications(userId));
    }

    @PatchMapping("{id}/mark-as-read")
    public ResponseEntity<?> markAsRead(@PathVariable UUID id) {
        return ResponseEntity.ok(notificationService.markAsRead(id));
    }

    @GetMapping("/get-all")
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(notificationService.getAll());
    }
}