package com.example.mscourier.exception;
import com.example.mscourier.exception.courierexceptions.CourierNotFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import static com.example.mscourier.constants.ErrorCodes.COURIER_NOT_FOUND;
import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.NOT_FOUND;


@RestControllerAdvice
public class GlobalExceptionHandler {

    @ResponseStatus(NOT_FOUND)
    @ExceptionHandler(CourierNotFoundException.class)
    public ErrorResponse handleException(CourierNotFoundException ex) {
        return new ErrorResponse(COURIER_NOT_FOUND, ex.getMessage());
    }


    @ResponseStatus(BAD_REQUEST)
    @ExceptionHandler(Exception.class)
    public ErrorResponse handleException(Exception ex) {
        return new ErrorResponse("unexpected.error", ex.getMessage());
    }
}
