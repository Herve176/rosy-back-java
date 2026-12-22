package linker.user.model.user;

import linker.user.model.Permission;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document("user")
@AllArgsConstructor
@Getter
public class User {
    @Id
    private String id;
    private String name;
    private String surname;
    private String email;
    private Phone phoneNumber;
    private Auth basicAuth;
    private List<Permission> permissions;
}
