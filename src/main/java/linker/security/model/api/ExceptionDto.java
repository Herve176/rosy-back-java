package linker.security.model.api;

import java.util.List;

public record ExceptionDto (
        String code,
        String message,
        List<String> opts
)
{ }