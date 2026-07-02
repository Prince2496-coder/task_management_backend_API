package assignment.Dto;

import assignment.Entity.UserRole;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class userrequest {
    private String name;
    private String password;
    private UserRole Role;
}


