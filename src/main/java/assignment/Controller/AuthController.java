package assignment.Controller;

import assignment.Dto.loginrequest;
import assignment.Dto.loginresponse;
import assignment.Dto.userrequest;
import assignment.Dto.userresponse;
import assignment.Entity.User;
import assignment.Service.UserService;
import assignment.utils.jwtutils;
import assignment.utils.securityUtils;
import jakarta.annotation.PostConstruct;
import lombok.Data;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@Data
public class AuthController {

    private final UserService userservice;
   private final jwtutils jwtUtils;
    private final securityUtils securityUtils;
    @PostMapping("/Register")
       public ResponseEntity<userresponse> Register(@RequestBody userrequest request){
        return ResponseEntity.ok(userservice.Register(request));
        }

       @PostMapping ("Login")
    public ResponseEntity<loginresponse> login(@RequestBody loginrequest request){
           try{
               User user = userservice.authenticated(request);
               String token = jwtUtils.generateJwtToken(user.getId(),user.getRole().name());
               return ResponseEntity.ok(new loginresponse(token , userservice.mappedtoResponse(user)))
                       ;
           }catch (Exception e){
               e.printStackTrace();
               return  ResponseEntity.status(401).build();
           }

       }
    @GetMapping("/admin/users")
    public ResponseEntity<?> getAllUsers() {

        return ResponseEntity.ok(userservice.getAllUsers());
    }



}
