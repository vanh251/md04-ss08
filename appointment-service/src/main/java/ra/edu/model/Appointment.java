package ra.edu.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Appointment {
    private Long id;
    private Long doctorId;
    private Long patientId;
    private String appointmentDate;
    private String reason;
    private String status;
    private Object doctorInfo;
    private Object patientInfo;
}
