package Starcenturi.example.Medicore.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.CrossOrigin;
//import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Starcenturi.example.Medicore.entity.Doctor;
import Starcenturi.example.Medicore.service.DoctorService;
import jakarta.servlet.http.HttpServletRequest;
@RequestMapping("/doctor")
@CrossOrigin("*")

@RestController
public class doctorController {
	
	@Autowired
     DoctorService doctorService;

	

	@PostMapping("/doctor")
	 public Doctor createDoctor(@RequestBody Doctor doctor) {
		return doctorService.CreateDoctor(doctor);
	}
	
	@PostMapping("/bulk")
	public List<Doctor> createDoctors(@RequestBody List<Doctor> doctors) {
	    return doctorService.saveAll(doctors);
	}
	
	@GetMapping("/doctor")
	public List<Doctor> getAllDoctor(){
		return doctorService.GetAllDoctors();
	}
	
	@GetMapping("/doctor/{id}")
    public Doctor getDoctorById(@PathVariable long id) {
        return doctorService.GetDoctorById(id);
    }
	
	@PutMapping("/doctor/{id}")
	public Doctor updateDoctor(@RequestBody Doctor doctor, @PathVariable long id) {
		return doctorService.UpdateDoctor(doctor,id);
	}
	
	@DeleteMapping("/doctor/{id}")
	public String DeleteDoctor(@PathVariable long id) {
		return doctorService.DeleteDoctor(id);
	}
	
	
	@GetMapping("/CSRFTocken")
	public CsrfToken getCsrfToken(HttpServletRequest request) {
		return (CsrfToken) request.getAttribute("_csrf");
	}
}

