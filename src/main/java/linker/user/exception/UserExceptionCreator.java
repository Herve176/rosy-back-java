package linker.user.exception;

import linker.security.model.ExceptionInfo;
import org.springframework.http.HttpStatus;

import java.util.List;

public class UserExceptionCreator {

    public static void wrongRoleException() {
        throw new UserException(
                new ExceptionInfo(
                        "WRONG_ROLE_PROVIDE",
                        "the role you sent is not yet supported",
                        HttpStatus.BAD_REQUEST,
                        List.of(
                                "APPLICANT",
                                "RECRUITER"
                        )
                )
        );
    }

    public static void loginAlreadyUsed() {
        throw new UserException(
                new ExceptionInfo(
                        "LOGIN_ALREADY_USED",
                        "Your login is already registered by another user",
                        HttpStatus.CONFLICT,
                        null
                )
        );
    }
}
