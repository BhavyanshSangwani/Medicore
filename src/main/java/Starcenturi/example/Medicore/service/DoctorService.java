package Starcenturi.example.Medicore.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Starcenturi.example.Medicore.entity.Doctor;
import Starcenturi.example.Medicore.entity.Patient;
import Starcenturi.example.Medicore.repository.DoctorRepo;
import Starcenturi.example.Medicore.repository.PatientRepo;
@Service
public class DoctorService {
	
	@Autowired 
	DoctorRepo doctorRepo;

	 @Autowired
	    private PatientRepo patientRepository;

	 public Doctor CreateDoctor(Doctor doctor) {
			
	       return doctorRepo.save(doctor);
	    }

	public List<Doctor> saveAll(List<Doctor> doctors) {
	    return doctorRepo.saveAll(doctors);
	}

	
	public List<Doctor> GetAllDoctors() {
		return doctorRepo.findAll();
	}


	public Doctor GetDoctorById(long id) {
		Optional<Doctor> doctor = doctorRepo.findById(id);
		if (doctor.isPresent()) {
			return doctor.get();
		} else {
			throw new RuntimeException("Doctor not found with ID: " + id);
		}
	}


	public Doctor UpdateDoctor(Doctor doctor, long id) {
        Optional<Doctor> existingDoctorOpt = doctorRepo.findById(id);

        if (existingDoctorOpt.isPresent()) {
            Doctor existingDoctor = existingDoctorOpt.get();

            // Update only if new values are provided
            if (doctor.getName() != null) {
                existingDoctor.setName(doctor.getName());
            }
            if (doctor.getEmail() != null) {
                existingDoctor.setEmail(doctor.getEmail());
            }
            if (doctor.getContactNo() != null) {
                existingDoctor.setContactNo(doctor.getContactNo());
            }

            // Save and return updated doctor
            return doctorRepo.save(existingDoctor);
        } else {
            throw new RuntimeException("Doctor not found with ID: " + id);
        }
    }


	public String DeleteDoctor(long id) {
		Optional<Doctor> op=doctorRepo.findById(id);
		if(op.isPresent()) {
			doctorRepo.deleteById(id);
		    return "Doctor deleted successfuly";
		}else {
		return "Doctor is not present with this id ";	
		}
	}


}
