package linker.security.service;

import linker.user.model.Role;
import linker.user.model.user.Auth;
import linker.user.model.user.User;
import linker.user.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {
    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    void loadUserByUsernameLoadsAccountRoleAsAuthority() {
        User user = new User(
                "id",
                "Admin",
                "Account",
                "admin@example.com",
                null,
                new Auth("admin@example.com", "password-hash", Role.ADMIN, true, 0, null),
                List.of()
        );
        when(userRepository.findByLogin("admin@example.com")).thenReturn(user);

        UserDetails userDetails = userService.loadUserByUsername("admin@example.com");

        assertEquals("admin@example.com", userDetails.getUsername());
        assertEquals("ROLE_ADMIN", userDetails.getAuthorities().iterator().next().getAuthority());
    }
}