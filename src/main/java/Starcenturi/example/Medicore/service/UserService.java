package Starcenturi.example.Medicore.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import Starcenturi.example.Medicore.entity.Users;
import Starcenturi.example.Medicore.repository.UserRepo;

@Service
public class UserService {
	
	@Autowired
   private 	UserRepo userRepo;
	
	
	@Autowired
	private AuthenticationManager authManager;
	
	@Autowired
	private JWTService jwtService;
	
	private BCryptPasswordEncoder encoder =new BCryptPasswordEncoder(12);

	public Users Createuser(Users user) {
	user.setPassword(encoder.encode(user.getPassword()));
	System.out.println("inside register api controlller");
		return userRepo.save(user);
	}

	public List<Users> FindUsers() {
		return userRepo.findAll();
	}

	public String varify(Users user) {
		Authentication authentication= 
				authManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));
		if(authentication.isAuthenticated())
		return jwtService.generateToken(user.getUsername());
		
		return "fail";
	}



}
