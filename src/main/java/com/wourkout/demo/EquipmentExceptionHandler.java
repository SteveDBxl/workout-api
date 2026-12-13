package com.wourkout.demo;

import com.wourkout.demo.controller.EquipmentController;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice(assignableTypes = EquipmentController.class)
public class EquipmentExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Map<String, String>>> handleValidationErrors(
            MethodArgumentNotValidException exception) {
        List<FieldError> fieldsErrors = exception.getBindingResult().getFieldErrors();
        Map<String, String> errors = new LinkedHashMap<>();
        for(int i=0; i< fieldsErrors.size();i++){
            FieldError fieldError = fieldsErrors.get(i);
            errors.put(fieldError.getField(), fieldError.getDefaultMessage());
        }
        Map<String, Map<String, String>> responseBody = Map.of("errors", errors);
        return ResponseEntity.badRequest().body(responseBody);
    }
}
