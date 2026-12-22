package linker.user.exception;

import linker.security.model.ExceptionInfo;
import lombok.Getter;

@Getter
public class UserException extends RuntimeException {
    private final ExceptionInfo exceptionInfo;

    public UserException(ExceptionInfo exceptionInfo) {
        super(exceptionInfo.message());
        this.exceptionInfo = exceptionInfo;
    }

}
