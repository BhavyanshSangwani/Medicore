package Starcenturi.example.Medicore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import Starcenturi.example.Medicore.entity.Patient;

public interface PatientRepo extends JpaRepository<Patient, Long> {
}