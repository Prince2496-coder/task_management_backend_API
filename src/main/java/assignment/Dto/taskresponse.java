package assignment.Dto;

import assignment.Entity.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class taskresponse {
    private String id;
    private String title;
    private String description;
    private User user;
}
