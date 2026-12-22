package linker.security.controller;

import linker.security.exception.SecurityException;
import linker.security.mapper.ExceptionMapper;
import linker.security.model.ExceptionInfo;
import linker.security.model.api.ExceptionDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice
public class SecurityExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler({ SecurityException.class })
    @ResponseBody
    public ResponseEntity<ExceptionDto> handleSecurityException(SecurityException e) {
        ExceptionInfo exceptionInfo = e.getExceptionInfo();
        ExceptionDto exceptionDto = ExceptionMapper.toDto(exceptionInfo);

        return new ResponseEntity<>(exceptionDto, exceptionInfo.httpStatusCode());
    }
}