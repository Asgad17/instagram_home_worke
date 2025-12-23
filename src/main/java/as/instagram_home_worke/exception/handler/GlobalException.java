package as.instagram_home_worke.exception.handler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import as.instagram_home_worke.dto.exceptionDto.ExceptionResponse;
import as.instagram_home_worke.exception.*;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice //позволяет обрабатывать исключения во всем приложении централизованно
public class GlobalException {

    @ExceptionHandler(AlreadyExistsException.class) //для обработки исключения в методах контролера
    @ResponseStatus(HttpStatus.CONFLICT) //409
    //@ResponseStatus - определяет, какой статус должен вернуться клиенту при выбросе исключений
    public ExceptionResponse handlerAlreadyExistsException(AlreadyExistsException e) {
        return ExceptionResponse.builder().status(HttpStatus.CONFLICT).exceptionName(e.getClass().getSimpleName()).message(e.getMessage()).build();
    }

    @ExceptionHandler(BadRequestException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST) //400
    public ExceptionResponse handlerBadRequestException(BadRequestException e) {
        return ExceptionResponse.builder().status(HttpStatus.BAD_REQUEST).exceptionName(e.getClass().getSimpleName()).message(e.getMessage()).build();
    }

    @ExceptionHandler(BadCredentialsException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED) //401
    public ExceptionResponse handlerBadCredentialsException(BadCredentialsException e) {
        return ExceptionResponse.builder().status(HttpStatus.UNAUTHORIZED).exceptionName(e.getClass().getSimpleName()).message(e.getMessage()).build();
    }

    @ExceptionHandler(NoSuchElementException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND) //404
    public ExceptionResponse handlerNoSuchElementException(NoSuchElementException e) {
        return ExceptionResponse.builder().status(HttpStatus.NOT_FOUND).exceptionName(e.getClass().getSimpleName()).message(e.getMessage()).build();
    }

    @ExceptionHandler(NotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND) //404
    public ExceptionResponse handlerNotFoundException(NotFoundException e) {
        return ExceptionResponse.builder().status(HttpStatus.NOT_FOUND).exceptionName(e.getClass().getSimpleName()).message(e.getMessage()).build();
    }

    @ExceptionHandler(AccessIsDeniedException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN) //403
    public ExceptionResponse handlerAccessIsDeniedException(AccessIsDeniedException e) {
        return ExceptionResponse.builder().status(HttpStatus.FORBIDDEN).exceptionName(e.getClass().getSimpleName()).message(e.getMessage()).build();
    }

    @ExceptionHandler(UserMismatchException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public ExceptionResponse handelUserMismatchException(UserMismatchException e) {
        return ExceptionResponse.builder().status(HttpStatus.FORBIDDEN).exceptionName(e.getClass().getSimpleName()).message(e.getMessage()).build();
    }

    //for working our validation annotation:
    @ExceptionHandler(org.springframework.web.bind.MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handlerMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        Map<String, String> errors = new HashMap<>();
        /*e.getBindingResult().getFieldErrors()
                .forEach(err -> errors.put(err.getField(), err.getDefaultMessage()));
        ExceptionResponse exceptionResponse = ExceptionResponse.builder()
                .status(HttpStatus.BAD_REQUEST)
                .message(errors.toString()) // можно использовать Map как строку
                .exceptionName(e.getClass().getSimpleName())
                .build();
        return ResponseEntity.badRequest().body(exceptionResponse);*/

        for (FieldError error : e.getBindingResult().getFieldErrors()) {
            errors.put(error.getField(), error.getDefaultMessage());
        }
        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(UsernameNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ExceptionResponse handlerUsernameNotFoundException(UsernameNotFoundException e) {
        return ExceptionResponse.builder().status(HttpStatus.NOT_FOUND).exceptionName(e.getClass().getSimpleName()).message(e.getMessage()).build();
    }

    @ExceptionHandler(JwtAuthenticationException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public ExceptionResponse handlerJwtAuthenticationException(JwtAuthenticationException e) {
        return ExceptionResponse.builder().status(HttpStatus.UNAUTHORIZED).exceptionName(e.getClass().getSimpleName()).message(e.getMessage()).build();
    }
}