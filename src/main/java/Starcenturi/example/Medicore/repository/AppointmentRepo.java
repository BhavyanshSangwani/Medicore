package Starcenturi.example.Medicore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import Starcenturi.example.Medicore.entity.Appointment;

public interface AppointmentRepo extends JpaRepository<Appointment, Long> {

}
