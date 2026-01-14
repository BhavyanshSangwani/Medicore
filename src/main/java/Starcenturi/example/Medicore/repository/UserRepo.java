package Starcenturi.example.Medicore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Starcenturi.example.Medicore.entity.Users;

@Repository
public interface UserRepo extends JpaRepository<Users, Long> {
	
	Users findByUsername(String username);

}
