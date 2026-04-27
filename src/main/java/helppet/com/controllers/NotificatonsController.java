package helppet.com.controllers;

import helppet.com.controllers.domain.NotificationInput;
import helppet.com.controllers.domain.NotificationOutput;
import helppet.com.dtos.NotificationsRequestDTO;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class NotificatonsController {

    @MessageMapping("new-notification")
    @SendTo("/user")
    public NotificationOutput newMassege(NotificationInput input){
        return new NotificationOutput("New messege: " + input.user() + ": " + input.message());
    }
}
