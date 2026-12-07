package br.com.rampageSneakers.demo.rampageSneakers.infraestructure;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.persistence.EntityNotFoundException;

@RestControllerAdvice 
public class ExceptionHandle{
    
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity treatExcess(){
        return ResponseEntity.notFound().build();
    }


}
