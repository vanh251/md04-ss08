package ra.edu.integration;

import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class PatientIntegrationService {

    private final RestTemplate restTemplate;

    @Value("${services.patient.url}")
    private String patientServiceUrl;

    // BT3 - Retry: tự động thử lại tối đa 3 lần, mỗi lần cách nhau 2 giây
    // khi gặp ResourceAccessException (patient-service không kết nối được)
    @Retry(name = "patientRetry")
    public Map<String, Object> getPatientInfo(Long patientId) {
        log.info("Calling patient-service for patientId={}", patientId);
        String url = patientServiceUrl + "/api/v1/patients/" + patientId;
        return restTemplate.getForObject(url, Map.class);
    }
}
