package linker.security.exception;

import linker.security.model.ExceptionInfo;
import lombok.Getter;

@Getter
public class SecurityException extends RuntimeException {
    private final ExceptionInfo exceptionInfo;

    public SecurityException(ExceptionInfo exceptionInfo) {
        super(exceptionInfo.message());
        this.exceptionInfo = exceptionInfo;
    }

}
