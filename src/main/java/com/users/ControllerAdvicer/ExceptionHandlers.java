package com.users.ControllerAdvicer;

import com.users.ExceptionDto.ArthimeticExDto;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;


@ControllerAdvice
public class ExceptionHandlers {

    @ExceptionHandler(ArithmeticException.class)
    public ResponseEntity<ArthimeticExDto> ArithmeticExceptionHandler( ){
            ArthimeticExDto arthimeticExDto = new ArthimeticExDto();
            arthimeticExDto.setMessage("Arithmetic Exception Occurred");
            return new ResponseEntity<>(arthimeticExDto, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ArthimeticExDto> RutimeExceptionHandler( ){
        ArthimeticExDto arthimeticExDto = new ArthimeticExDto();
        arthimeticExDto.setMessage("Runtime Exception Occurred");
        return new ResponseEntity<>(arthimeticExDto, HttpStatus.BAD_REQUEST);
    }
}
