package linker.security.model;

import org.springframework.http.HttpStatusCode;

import java.util.List;

public record ExceptionInfo (
        String code,
        String message,
        HttpStatusCode httpStatusCode,
        List<String> opts
)
{ }
