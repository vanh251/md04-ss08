package ra.edu.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ra.edu.integration.DoctorIntegrationService;
import ra.edu.integration.PatientIntegrationService;
import ra.edu.model.Appointment;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final DoctorIntegrationService doctorIntegrationService;
    private final PatientIntegrationService patientIntegrationService;

    private static final List<Appointment> appointments = new ArrayList<>();
    private static long idCounter = 1;

    public Appointment createAppointment(Long doctorId, Long patientId, String date, String reason) {
        // Gọi doctor-service (có Circuit Breaker + Fallback)
        Map<String, Object> doctorInfo = doctorIntegrationService.getDoctorInfo(doctorId);

        // Gọi patient-service (có Retry)
        Map<String, Object> patientInfo = patientIntegrationService.getPatientInfo(patientId);

        Appointment appointment = Appointment.builder()
                .id(idCounter++)
                .doctorId(doctorId)
                .patientId(patientId)
                .appointmentDate(date)
                .reason(reason)
                .status("CONFIRMED")
                .doctorInfo(doctorInfo)
                .patientInfo(patientInfo)
                .build();

        appointments.add(appointment);
        return appointment;
    }

    public Optional<Appointment> findById(Long id) {
        return appointments.stream().filter(a -> a.getId().equals(id)).findFirst();
    }

    public List<Appointment> findAll() {
        return appointments;
    }
}
