package linker.security.model.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record AuthRequest(
        @NotNull(message = "Login must be provide")
        @NotBlank(message = "Login cannot be blank")
        String login,

        @NotNull(message = "Password must be provide")
        @Size(min = 8, message = "Password must be at least 8 characters long")
        @NotBlank(message = "Password cannot be blank")
        String password
) {}
