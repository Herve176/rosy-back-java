package linker.user.mapper;

import linker.user.exception.UserExceptionCreator;
import linker.user.model.Role;
import linker.user.model.api.PhoneRequest;
import linker.user.model.api.UserRequest;
import linker.user.model.user.Auth;
import linker.user.model.user.Phone;
import linker.user.model.user.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class UserMapper {
    private final PasswordEncoder passwordEncoder;

    public UserMapper(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    public User toUser(UserRequest userRequest) {
        Optional<Role> optionalRole = Role.fromString(userRequest.role());
        PhoneRequest phoneRequest = userRequest.phoneNumber();

        if (optionalRole.isEmpty() || optionalRole.get() == Role.ADMIN)
            UserExceptionCreator.wrongRoleException();

        String hashPassword = passwordEncoder.encode(userRequest.password());
        Auth auth = new Auth(userRequest.email(), hashPassword, optionalRole.get());
        Phone phone = new Phone(phoneRequest.countryCode(), phoneRequest.numberIndex(), phoneRequest.phoneNumber());

        return new User(null, userRequest.name(),
                userRequest.surname(), userRequest.email(),
                phone, auth, null);
    }
}
