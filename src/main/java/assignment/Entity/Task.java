package assignment.Entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.Map;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Task {
  @Id
    @GeneratedValue(strategy = GenerationType.UUID)

    private String id;
   private String title;
  private String description;

  @JdbcTypeCode(SqlTypes.JSON)
  @Column(columnDefinition = "json")
  private Map<String,Object> additionalmatrics;

  @ManyToOne
  @JoinColumn(name = "user_id" ,  nullable = false, foreignKey = @ForeignKey(name ="task_id")  )
  private User user;

}
