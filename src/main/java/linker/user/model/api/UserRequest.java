package linker.user.model.api;

import jakarta.validation.Constraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UserRequest (
    @NotNull @NotBlank String email,
    @NotNull @NotBlank String password,
    @NotNull @NotBlank String name,
    @NotNull @NotBlank String surname,
    @NotNull PhoneRequest phoneNumber,
    @NotNull @NotBlank String role
) {}
