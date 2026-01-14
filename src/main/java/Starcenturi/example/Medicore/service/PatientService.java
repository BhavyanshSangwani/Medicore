package Starcenturi.example.Medicore.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Starcenturi.example.Medicore.entity.Patient;
import Starcenturi.example.Medicore.entity.Prescreption;
import Starcenturi.example.Medicore.repository.PatientRepo;
import Starcenturi.example.Medicore.repository.PrescriptionRepo;

@Service
public class PatientService {

    @Autowired
    private PatientRepo patientRepo;

    
    public Patient createPatient(Patient patient) {
		return patientRepo.save(patient);
	}
    public List<Patient> createPatientsBulk(List<Patient> patients) {
        return patientRepo.saveAll(patients);
    }

    public List<Patient> getAllPatients() {
        return patientRepo.findAll();
    }

    public Patient getPatientById(Long id) {
        return patientRepo.findById(id).orElse(null);
    }
    // ✅ Update Patient
    public Patient updatePatient(Long id, Patient updatedPatient) {
        Optional<Patient> existingPatientOpt = patientRepo.findById(id);

        if (existingPatientOpt.isPresent()) {
            Patient existingPatient = existingPatientOpt.get();
            existingPatient.setName(updatedPatient.getName());
            existingPatient.setAge(updatedPatient.getAge());
            existingPatient.setGender(updatedPatient.getGender());
            return patientRepo.save(existingPatient);
        } else {
            throw new RuntimeException("Patient not found with ID: " + id);
        }
    }

    // ✅ Delete Patient
    public void deletePatient(Long id) {
        if (!patientRepo.existsById(id)) {
            throw new RuntimeException("Patient not found with ID: " + id);
        }
        patientRepo.deleteById(id);
    }

	
}