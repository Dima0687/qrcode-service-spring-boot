package de.eisner.qrcodeservicespringboot.exception;

import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

/**
 * Global exception handler that intercepts exceptions thrown by controllers.
 * Formats validation errors into a consistent {@link ErrorResponse} format.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Handles validation failures for request parameters.
     * Prioritizes specific fields (contents, size, correction, type) to meet API requirements.
     *
     * @param ex the validation exception containing binding results
     * @return an {@link ErrorResponse} with the highest priority error message
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleValidationException(MethodArgumentNotValidException ex) {
        List<FieldError> fieldErrors = ex.getBindingResult().getFieldErrors();

        // Priority for hyperskill tests
        FieldError contentsError = fieldErrors.stream()
                .filter(error -> "contents".equalsIgnoreCase(error.getField()))
                .findFirst()
                .orElse(null);
        
        if (contentsError != null) {
            return new ErrorResponse(contentsError.getDefaultMessage());
        }
        
        FieldError sizeError = fieldErrors.stream()
                .filter(error -> "size".equalsIgnoreCase(error.getField()))
                .findFirst()
                .orElse(null);

        if (sizeError != null) {
            return new ErrorResponse(sizeError.getDefaultMessage());
        }

        FieldError correctionError = fieldErrors.stream()
                .filter(error -> "correction".equalsIgnoreCase(error.getField()))
                .findFirst()
                .orElse(null);

        if (correctionError != null) {
            return new ErrorResponse(correctionError.getDefaultMessage());
        }

        FieldError typeError = fieldErrors.stream()
                .filter(error -> "type".equalsIgnoreCase(error.getField()))
                .findFirst()
                .orElse(null);

        if (typeError != null) {
            return new ErrorResponse(typeError.getDefaultMessage());
        }


        return new ErrorResponse(fieldErrors.getFirst().getDefaultMessage());
    }
}
