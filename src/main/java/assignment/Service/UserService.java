package assignment.Service;

import assignment.Dto.loginrequest;
import assignment.Dto.userrequest;
import assignment.Dto.userresponse;
import assignment.Entity.User;
import assignment.Entity.UserRole;
import assignment.Repo.UserRepo;
import lombok.Data;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Data
public class UserService {
    private final UserRepo userrepo;
    private final PasswordEncoder passwordEncoder;
    public userresponse Register( userrequest request){
        if(userrepo.existsByName(request.getName())){
            throw new RuntimeException("Username already exists");
        }
        UserRole role = request.getRole() !=null ? request.getRole() : UserRole.USER;
        User user = User.builder()
                .name(request.getName())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(role)
                .build();
        User saveduser = userrepo.save(user);
        return mappedtoResponse(saveduser);

    }

    public userresponse mappedtoResponse(User saveduser) {
        userresponse response = new userresponse();
        response.setName(saveduser.getName());
        response.setPassword(saveduser.getPassword());
        response.setRole(saveduser.getRole());
        response.setCreatedAt(saveduser.getCreatedAt());
        return response;
    }

    public User authenticated(loginrequest request) {
        User user = userrepo.findByname(request.getName());
        if(user==null){
            throw new RuntimeException("Invalid Credentials");
        }
        if (!passwordEncoder.matches(request.getPassword(),user.getPassword())) {
            throw new RuntimeException("Invalid Credentials");
        }
        return user;
    }

    public List<User> getAllUsers() {

        return userrepo.findAll();
    }
}
