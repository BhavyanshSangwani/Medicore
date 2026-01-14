package Starcenturi.example.Medicore.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import Starcenturi.example.Medicore.entity.Prescreption;
import Starcenturi.example.Medicore.service.PrescriptionService;

import java.util.List;

@RestController
@RequestMapping("/prescriptions")
@CrossOrigin(origins = "*")
public class prescriptionController {

    @Autowired
    private PrescriptionService prescriptionService;

    // ✅ 1. Create Prescription
    @PostMapping("/add")
    public ResponseEntity<Prescreption> createPrescription(@RequestBody Prescreption prescreption) {
        return prescriptionService.createPrescription(prescreption);
    }
    @PostMapping("/bulk")
    public List<Prescreption> addAllPrescreption(@RequestBody List<Prescreption> prescreption){
    	return prescriptionService.addAllPrescreption(prescreption);
    }

    // ✅ 2. Get All Prescriptions
    @GetMapping("/all")
    public ResponseEntity<List<Prescreption>> getAllPrescriptions() {
        return prescriptionService.getAllPrescriptions();
    }

    // ✅ 3. Get Prescription by ID
    @GetMapping("/{id}")
    public ResponseEntity<Prescreption> getPrescriptionById(@PathVariable Long id) {
        return prescriptionService.getPrescriptionById(id);
    }

    // ✅ 4. Update Prescription
    @PutMapping("/update/{id}")
    public ResponseEntity<Prescreption> updatePrescription(@PathVariable Long id, @RequestBody Prescreption prescreption) {
        return prescriptionService.updatePrescription(id, prescreption);
    }

    // ✅ 5. Delete Prescription
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deletePrescription(@PathVariable Long id) {
        return prescriptionService.deletePrescription(id);
    }
}