package linker.user.model.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PhoneRequest (
        @NotNull @NotBlank String countryCode,
        @NotNull @NotBlank String numberIndex,
        @NotNull @NotBlank String phoneNumber
) {}
