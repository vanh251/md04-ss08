package ra.edu.integration;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import ra.edu.dto.ApiResponseError;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class DoctorIntegrationService {

    private final RestTemplate restTemplate;

    @Value("${services.doctor.url}")
    private String doctorServiceUrl;

    // BT1 - Circuit Breaker: mở mạch khi doctor-service liên tục thất bại
    // BT2 - Fallback: trả về lỗi 503 khi mạch đang mở
    @CircuitBreaker(name = "doctorServiceCB", fallbackMethod = "getDoctorFallback")
    public Map<String, Object> getDoctorInfo(Long doctorId) {
        String url = doctorServiceUrl + "/api/v1/doctors/" + doctorId;
        return restTemplate.getForObject(url, Map.class);
    }

    // Fallback: signature phải khớp với method gốc + thêm Throwable ở cuối
    public Map<String, Object> getDoctorFallback(Long doctorId, Throwable t) {
        ApiResponseError error = ApiResponseError.builder()
                .message("Hiện tại không thể kiểm tra thông tin bác sĩ, vui lòng thử lại sau vài giây")
                .status(503)
                .error("Doctor Service Error")
                .timestamp(LocalDateTime.now().toString())
                .build();

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("message", error.getMessage());
        result.put("status", error.getStatus());
        result.put("error", error.getError());
        result.put("timestamp", error.getTimestamp());
        return result;
    }
}
