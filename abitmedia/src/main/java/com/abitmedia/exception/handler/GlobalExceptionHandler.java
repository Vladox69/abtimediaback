package com.abitmedia.exception.handler;

import com.abitmedia.exception.UnauthorizedException;
import com.abitmedia.model.response.Response;
import com.abitmedia.task.exception.TaskNotFound;
import com.abitmedia.user.exception.UserAlreadyExistsException;
import com.abitmedia.user.exception.UserNotFound;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(value = {MethodArgumentNotValidException.class})
    public ResponseEntity<Map<String, String>> handleValidation(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage())
        );
        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(value = {UnauthorizedException.class})
    public ResponseEntity<Object> handlerUnauthorizedException(UnauthorizedException unauthorizedException){
        Response response = new Response(null,unauthorizedException.getMessage());
        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(response);
    }

    @ExceptionHandler(value = {UserAlreadyExistsException.class})
    public ResponseEntity<Object> handlerUserAlreadyExistsException(UserAlreadyExistsException userAlreadyExistsException){
        Response response = new Response(null,userAlreadyExistsException.getMessage());
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(response);
    }

    @ExceptionHandler(value = {UserNotFound.class})
    public ResponseEntity<Object> handlerUserNotFound(UserNotFound userNotFound){
        Response response = new Response(null,userNotFound.getMessage());
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(response);
    }

    @ExceptionHandler(value = {TaskNotFound.class})
    public ResponseEntity<Object> handlerTaskNotFound(TaskNotFound taskNotFound){
        Response response = new Response(null,taskNotFound.getMessage());
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(response);
    }

}
