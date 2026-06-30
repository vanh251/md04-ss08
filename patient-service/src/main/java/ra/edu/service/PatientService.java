package ra.edu.service;

import org.springframework.stereotype.Service;
import ra.edu.model.Patient;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PatientService {

    private static final List<Patient> patients = new ArrayList<>();

    static {
        patients.add(new Patient(1L, "Nguyen Thi Mai", 30, "0911111111", "mai@gmail.com", "Ha Noi"));
        patients.add(new Patient(2L, "Tran Van Nam", 45, "0922222222", "nam@gmail.com", "Ho Chi Minh"));
        patients.add(new Patient(3L, "Le Thi Oanh", 25, "0933333333", "oanh@gmail.com", "Da Nang"));
        patients.add(new Patient(4L, "Pham Van Phu", 60, "0944444444", "phu@gmail.com", "Can Tho"));
        patients.add(new Patient(5L, "Hoang Thi Quynh", 35, "0955555555", "quynh@gmail.com", "Hue"));
    }

    public Optional<Patient> findById(Long id) {
        return patients.stream().filter(p -> p.getId().equals(id)).findFirst();
    }

    public List<Patient> findAll() {
        return patients;
    }
}
