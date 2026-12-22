package linker.security.exception;

import linker.security.model.ExceptionInfo;
import org.springframework.http.HttpStatus;

public class SecurityExceptionCreator {

    public static void noTokenProvideException() throws SecurityException {
        throw new SecurityException(
                new ExceptionInfo(
                        "NO_TOKEN_PROVIDE",
                        "No token where found in the header of you request",
                        HttpStatus.NOT_FOUND,
                        null
                )
        );
    }

    public static void invalidTokenException() throws SecurityException {
        throw new SecurityException(
                new ExceptionInfo(
                        "INVALID_TOKEN_PROVIDE",
                        "Your token are either invalid or expired, please login",
                        HttpStatus.FORBIDDEN,
                        null
                )
        );
    }

    public static void userCredentialsNotFoundException() {
        throw new SecurityException(
                new ExceptionInfo(
                        "USER_NOT_FOUND",
                        "Account not found",
                        HttpStatus.OK,
                        null
                )
        );
    }
}
