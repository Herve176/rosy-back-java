package linker.security.service;

import linker.security.exception.SecurityException;
import linker.security.model.api.AuthRequest;
import linker.user.model.Role;
import linker.user.model.user.Auth;
import linker.user.model.user.User;
import linker.user.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {
    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    private User user;
    private Auth auth;

    @BeforeEach
    void setUp() {
        auth = new Auth("admin@example.com", "password-hash", Role.ADMIN, true, 0, null);
        user = new User(
                "id",
                "Admin",
                "Account",
                "admin@example.com",
                null,
                auth,
                List.of()
        );
    }

    @Test
    void loadUserByUsernameLoadsAccountRoleAsAuthority() {
        when(userRepository.findByLogin("admin@example.com")).thenReturn(user);

        UserDetails userDetails = userService.loadUserByUsername("admin@example.com");

        assertEquals("admin@example.com", userDetails.getUsername());
        assertEquals("ROLE_ADMIN", userDetails.getAuthorities().iterator().next().getAuthority());
    }

    @Test
    void verifyUserCredentialUpdatesLastConnexionAndPersistsUser() {
        when(userRepository.findByLogin("admin@example.com")).thenReturn(user);
        when(passwordEncoder.matches("correct-password", "password-hash")).thenReturn(true);

        userService.verifyUserCredential(new AuthRequest("admin@example.com", "correct-password"));

        assertNotNull(auth.getLastConnexion());
        assertEquals(0, auth.getLostConnexion());
        verify(userRepository).save(user);
    }

    @Test
    void verifyUserCredentialIncrementsLostConnexionAndRejectsInvalidPassword() {
        when(userRepository.findByLogin("admin@example.com")).thenReturn(user);
        when(passwordEncoder.matches("wrong-password", "password-hash")).thenReturn(false);

        SecurityException exception = assertThrows(
                SecurityException.class,
                () -> userService.verifyUserCredential(new AuthRequest("admin@example.com", "wrong-password"))
        );

        assertEquals("USER_NOT_FOUND", exception.getExceptionInfo().code());
        assertEquals(1, auth.getLostConnexion());
        assertNull(auth.getLastConnexion());
        verify(userRepository).save(user);
    }

    @Test
    void verifyUserCredentialRejectsUnknownAccountWithoutSaving() {
        when(userRepository.findByLogin("missing@example.com")).thenReturn(null);

        SecurityException exception = assertThrows(
                SecurityException.class,
                () -> userService.verifyUserCredential(new AuthRequest("missing@example.com", "correct-password"))
        );

        assertEquals("USER_NOT_FOUND", exception.getExceptionInfo().code());
        verify(userRepository, never()).save(org.mockito.ArgumentMatchers.any(User.class));
    }
}