package assignment.Dto;

import assignment.Entity.UserRole;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class userresponse {
    private String name;
    private String password;
    private UserRole role;
    private LocalDateTime createdAt;
}
