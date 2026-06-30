package ra.edu.exception;

import io.github.resilience4j.circuitbreaker.CallNotPermittedException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.ResourceAccessException;
import ra.edu.dto.ApiResponseError;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Retry đã hết lần thử — patient-service vẫn không kết nối được
    @ExceptionHandler(ResourceAccessException.class)
    public ResponseEntity<ApiResponseError> handleResourceAccessException(ResourceAccessException ex) {
        ApiResponseError error = ApiResponseError.builder()
                .message("Patient service is unavailable after maximum retry attempts. Please try again later.")
                .status(503)
                .error("Service Unavailable")
                .timestamp(LocalDateTime.now().toString())
                .build();
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(error);
    }

    // Circuit Breaker đang OPEN và không có fallback nào khác
    @ExceptionHandler(CallNotPermittedException.class)
    public ResponseEntity<ApiResponseError> handleCallNotPermitted(CallNotPermittedException ex) {
        ApiResponseError error = ApiResponseError.builder()
                .message("Circuit breaker is OPEN. Service is temporarily blocked.")
                .status(503)
                .error("Service Unavailable")
                .timestamp(LocalDateTime.now().toString())
                .build();
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(error);
    }
}
