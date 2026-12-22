package linker.security.mapper;

import linker.security.model.ExceptionInfo;
import linker.security.model.api.ExceptionDto;

public class ExceptionMapper {
    public static ExceptionDto toDto(ExceptionInfo exceptionInfo) {
        return new ExceptionDto(exceptionInfo.code(), exceptionInfo.message(), exceptionInfo.opts());
    }
}
