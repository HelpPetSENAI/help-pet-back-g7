package helppet.com.services;

import helppet.com.dtos.UserRequestDTO;
import helppet.com.entities.User;
import helppet.com.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepo;

    public String addUser(UserRequestDTO dto){
        User user = new User(
                dto.getFull_name(),
                dto.getEmail(),
                dto.getPassword(),
                dto.getPhone(),
                dto.getCep());
        userRepo.save(user);
        return "User added successfully";
    }
}
