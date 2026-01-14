package Starcenturi.example.Medicore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Starcenturi.example.Medicore.entity.Doctor;

@Repository
public interface DoctorRepo extends JpaRepository<Doctor, Long> {

}
