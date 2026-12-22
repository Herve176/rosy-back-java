package linker.user.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class RoleTest {
    private final String ANY_WRONG_ROLE = "ANY_WRONG!";

    @Test
    void givenString_whenNotWrongRole_ShouldReturnOptionalWithRoleInside() {
        // Given
        String[] roles = Arrays.stream(Role.values()).map(Enum::name).toArray(String[]::new);

        Role[] expectedArray = Role.values();
        // When
        for(int i = 0; i < roles.length; i++) {
            Optional<Role> result = Role.fromString(roles[i]);

            // Then
            assertTrue(result.isPresent());
            assertEquals(expectedArray[i], result.get());
        }
    }

    @Test
    void givenString_whenWringRole_ShouldReturnEmptyOptional() {

        // When
        Optional<Role> result = Role.fromString(ANY_WRONG_ROLE);

        // Then
        assertTrue(result.isEmpty());
    }

}