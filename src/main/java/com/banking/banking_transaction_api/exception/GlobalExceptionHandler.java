package com.banking.banking_transaction_api.exception;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.HashMap;

@RestControllerAdvice
public class GlobalExceptionHandler {

   @ExceptionHandler(AccountNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleAccoundNotFound(
            AccountNotFoundException ex) {

       return new ResponseEntity<>(
               Map.of("message", ex.getMessage()),
               HttpStatus.NOT_FOUND
       );
   }

   @ExceptionHandler(InsufficientBalanceException.class)
    public ResponseEntity<Map<String, String>> handleInsufficientBalanceException(
            InsufficientBalanceException ex ){

       return new ResponseEntity<>(
               Map.of("message", ex.getMessage()),
               HttpStatus.BAD_REQUEST
       );
   }

   @ExceptionHandler(InvalidAmountException.class)
    public ResponseEntity<Map<String, String>> handleInvalidAmountException(
            InvalidAmountException ex ){

       return new ResponseEntity<>(
               Map.of("message", ex.getMessage()),
               HttpStatus.BAD_REQUEST
       );
   }

   @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationErrors(
            MethodArgumentNotValidException ex){

       Map<String, String> errors = new HashMap<>();

       ex.getBindingResult()
               .getFieldErrors()
               .forEach(error -> errors.put(
                       error.getField(),
                       error.getDefaultMessage()
               ));

       return new ResponseEntity<>(
               errors,
               HttpStatus.BAD_REQUEST
       );


   }


    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleCustomerNotFound(
            CustomerNotFoundException ex) {

        return new ResponseEntity<>(
                Map.of("message", ex.getMessage()),
                HttpStatus.NOT_FOUND
        );
    }



}
