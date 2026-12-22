package linker.user.mapper;

import linker.user.exception.UserException;
import linker.user.model.Role;
import linker.user.model.api.PhoneRequest;
import linker.user.model.api.UserRequest;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class UserMapperTest {
    @Test
    void publicAccountCreationCannotAssignAdminRole() {
        PasswordEncoder passwordEncoder = mock(PasswordEncoder.class);
        UserMapper userMapper = new UserMapper(passwordEncoder);
        UserRequest request = new UserRequest(
                "admin@example.com",
                "password",
                "Admin",
                "Account",
                new PhoneRequest("FR", "+33", "123456789"),
                "ADMIN"
        );

        assertThrows(UserException.class, () -> userMapper.toUser(request));
    }

    @Test
    void publicAccountCreationSupportsApplicantRole() {
        PasswordEncoder passwordEncoder = mock(PasswordEncoder.class);
        when(passwordEncoder.encode("password")).thenReturn("password-hash");
        UserMapper userMapper = new UserMapper(passwordEncoder);
        UserRequest request = new UserRequest(
                "applicant@example.com",
                "password",
                "Applicant",
                "Account",
                new PhoneRequest("FR", "+33", "123456789"),
                "APPLICANT"
        );

        assertEquals(Role.APPLICANT, userMapper.toUser(request).getBasicAuth().getRole());
    }
}