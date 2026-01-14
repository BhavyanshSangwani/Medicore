package Starcenturi.example.Medicore.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Starcenturi.example.Medicore.entity.Users;
import Starcenturi.example.Medicore.repository.UserRepo;
import Starcenturi.example.Medicore.service.UserService;

@RestController
@CrossOrigin(origins = "http://localhost:3001") 
public class UserController {
	
	@Autowired
	private UserService userService;
	
	@PostMapping("/register")
	public ResponseEntity<Users> createUser(@RequestBody Users user) {
		System.out.println("inside register api controlller");
		Users createuser = userService.Createuser(user);
		return new ResponseEntity<Users>(createuser,HttpStatus.OK);
	}
	
	
	@PostMapping("/auth/login")
	public String loginUser(@RequestBody Users user) {
		return  userService.varify(user);
		
		
//				userService.varifyUser(user);
		
	}
	@GetMapping("/User")
	public List<Users> findall(){
		return userService.FindUsers();
	}
	

}
