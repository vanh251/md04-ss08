package ra.edu.controller;

import io.github.resilience4j.ratelimiter.RequestNotPermitted;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.edu.model.Doctor;
import ra.edu.service.DoctorService;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService doctorService;

    @GetMapping
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(doctorService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return doctorService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // BT4 - Rate Limiter: giới hạn 6 request / 10 giây
    @GetMapping("/search")
    @RateLimiter(name = "searchDoctorLimit", fallbackMethod = "searchFallback")
    public ResponseEntity<?> search(@RequestParam(required = false) String keyword) {
        return ResponseEntity.ok(doctorService.search(keyword));
    }

    public ResponseEntity<?> searchFallback(String keyword, RequestNotPermitted ex) {
        Map<String, Object> error = new LinkedHashMap<>();
        error.put("data", "Bạn đã gửi quá 5 request mỗi 10 giây");
        error.put("message", "Error");
        error.put("status", 429);
        return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).body(error);
    }
}
