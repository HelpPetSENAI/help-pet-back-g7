package helppet.com.services;

import helppet.com.repositories.NotificationsRepository;
import helppet.com.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationsService {

    private final NotificationsRepository notificationsRepo;
    private final UserRepository userRepo;


}
