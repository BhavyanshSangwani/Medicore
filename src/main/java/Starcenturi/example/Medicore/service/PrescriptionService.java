package Starcenturi.example.Medicore.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import Starcenturi.example.Medicore.entity.Prescreption;
import Starcenturi.example.Medicore.repository.PrescriptionRepo;


@Service
public class PrescriptionService {

    @Autowired
    private PrescriptionRepo prescriptionRepo;

    // ✅ Create Prescription
    public ResponseEntity<Prescreption> createPrescription(Prescreption prescreption) {
        Prescreption saved = prescriptionRepo.save(prescreption);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }
    

	public List<Prescreption> addAllPrescreption(List<Prescreption> prescreption) {
		return prescriptionRepo.saveAll(prescreption);
	}

    // ✅ Get All Prescriptions
    public ResponseEntity<List<Prescreption>> getAllPrescriptions() {
        List<Prescreption> list = prescriptionRepo.findAll();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    // ✅ Get Prescription by ID
    public ResponseEntity<Prescreption> getPrescriptionById(Long id) {
        Optional<Prescreption> optional = prescriptionRepo.findById(id);
        return optional.map(p -> new ResponseEntity<>(p, HttpStatus.OK))
                       .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // ✅ Update Prescription
    public ResponseEntity<Prescreption> updatePrescription(Long id, Prescreption updated) {
        Optional<Prescreption> existing = prescriptionRepo.findById(id);

        if (existing.isPresent()) {
            Prescreption pres = existing.get();

            pres.setMedicineName(updated.getMedicineName());
            pres.setDosage(updated.getDosage());
            pres.setPrecaution(updated.getPrecaution());
            pres.setDuration(updated.getDuration());
            pres.setFrequency(updated.getFrequency());
            pres.setPrescribedDate(updated.getPrescribedDate());
            pres.setRemarks(updated.getRemarks());
            pres.setStatus(updated.getStatus());
            

            Prescreption saved = prescriptionRepo.save(pres);
            return new ResponseEntity<>(saved, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // ✅ Delete Prescription
    public ResponseEntity<String> deletePrescription(Long id) {
        if (prescriptionRepo.existsById(id)) {
        	prescriptionRepo.deleteById(id);
            return new ResponseEntity<>("Prescription deleted successfully!", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Prescription not found!", HttpStatus.NOT_FOUND);
        }
    }

}