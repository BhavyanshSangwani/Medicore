package Starcenturi.example.Medicore.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import Starcenturi.example.Medicore.entity.Patient;
import Starcenturi.example.Medicore.service.PatientService;

import java.util.List;

@RestController
@RequestMapping("/patients")
@CrossOrigin("*") 
public class PatientController {

    @Autowired
    private PatientService patientService;

    // ✅ Create Patient
    @PostMapping("/create")
    public Patient createPatient(@RequestBody Patient patient) {
        return patientService.createPatient(patient);
    }
    @PostMapping("/bulk")
    public List<Patient> createPatientsBulk(@RequestBody List<Patient> patients) {
        return patientService.createPatientsBulk(patients);
    }

    // ✅ Get all Patients
    @GetMapping("/all")
    public List<Patient> getAllPatients() {
        return patientService.getAllPatients();
    }
    
    // ✅ Get Patient by ID
    @GetMapping("/{id}")
    public Patient getPatientById(@PathVariable Long id) {
        return patientService.getPatientById(id);
    }

    // ✅ Update Patient
    @PutMapping("/update/{id}")
    public Patient updatePatient(@PathVariable Long id, @RequestBody Patient patient) {
        return patientService.updatePatient(id, patient);
    }

    // ✅ Delete Patient
    @DeleteMapping("/delete/{id}")
    public String deletePatient(@PathVariable Long id) {
        patientService.deletePatient(id);
        return "Patient deleted successfully with ID: " + id;
    }
}