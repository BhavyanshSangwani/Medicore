package Starcenturi.example.Medicore.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Starcenturi.example.Medicore.entity.Appointment;
import Starcenturi.example.Medicore.repository.AppointmentRepo;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepo appointmentRepository;

    // ✅ Create Appointment
    public Appointment createAppointment(Appointment appointment) {
        return appointmentRepository.save(appointment);
    }

    

	public List<Appointment> addAllAppointment(List<Appointment> appointments) {
		return appointmentRepository.saveAll(appointments);
	}
    // ✅ Get All Appointments
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    // ✅ Get Appointment by ID
    public Appointment getAppointmentById(Long id) {
        Optional<Appointment> appointment = appointmentRepository.findById(id);
        return appointment.orElse(null);
    }

    // ✅ Update Appointment
    public Appointment updateAppointment(Long id, Appointment updatedAppointment) {
        Appointment existing = appointmentRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setAppointmentDate(updatedAppointment.getAppointmentDate());
            existing.setStatus(updatedAppointment.getStatus());
            existing.setRemarks(updatedAppointment.getRemarks());
            return appointmentRepository.save(existing);
        }
        return null;
    }

    // ✅ Delete Appointment
    public void deleteAppointment(Long id) {
        appointmentRepository.deleteById(id);
    }

}