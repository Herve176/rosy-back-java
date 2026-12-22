package linker.user.model.user;

import linker.user.model.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
public class Auth {
    private String login;
    private String hashPassword;
    private Role role;
    private boolean active;
    private int lostConnexion;
    private Date lastConnexion;

    public Auth(String login, String hashPassword, Role role) {
        this.login = login;
        this.hashPassword = hashPassword;
        this.role = role;
        this.active = false;
        this.lostConnexion = 0;
        this.lastConnexion = null;
    }

    public void increaseLostConnexion() {
        lostConnexion++;
    }

    public void updateLastConnexion() {
        this.lastConnexion = new Date();
    }
}
