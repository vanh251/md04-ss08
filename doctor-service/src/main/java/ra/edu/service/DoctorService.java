package ra.edu.service;

import org.springframework.stereotype.Service;
import ra.edu.model.Doctor;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class DoctorService {

    private static final List<Doctor> doctors = new ArrayList<>();

    static {
        doctors.add(new Doctor(1L, "Nguyen Van An", "Cardiology", "0901111111", "an@hospital.vn", "Bach Mai Hospital", 10));
        doctors.add(new Doctor(2L, "Tran Thi Bich", "Neurology", "0902222222", "bich@hospital.vn", "Viet Duc Hospital", 8));
        doctors.add(new Doctor(3L, "Le Van Cuong", "Orthopedics", "0903333333", "cuong@hospital.vn", "Cho Ray Hospital", 15));
        doctors.add(new Doctor(4L, "Pham Thi Dung", "Pediatrics", "0904444444", "dung@hospital.vn", "Nhi Dong Hospital", 5));
        doctors.add(new Doctor(5L, "Hoang Van Em", "Dermatology", "0905555555", "em@hospital.vn", "Da Lieu Hospital", 12));
    }

    public Optional<Doctor> findById(Long id) {
        return doctors.stream().filter(d -> d.getId().equals(id)).findFirst();
    }

    public List<Doctor> findAll() {
        return doctors;
    }

    public List<Doctor> search(String keyword) {
        if (keyword == null || keyword.isBlank()) return doctors;
        String kw = keyword.toLowerCase();
        return doctors.stream()
                .filter(d -> d.getName().toLowerCase().contains(kw)
                        || d.getSpecialization().toLowerCase().contains(kw)
                        || d.getHospital().toLowerCase().contains(kw))
                .collect(Collectors.toList());
    }
}
