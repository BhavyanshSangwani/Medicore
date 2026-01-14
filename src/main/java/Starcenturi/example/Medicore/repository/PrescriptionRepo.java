package Starcenturi.example.Medicore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import Starcenturi.example.Medicore.entity.Prescreption;

public interface PrescriptionRepo extends JpaRepository<Prescreption, Long> {

}
