package Starcenturi.example.Medicore.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import Starcenturi.example.Medicore.entity.UserPrincipal;
import Starcenturi.example.Medicore.entity.Users;
import Starcenturi.example.Medicore.repository.UserRepo;

@Service
public class MyUserDetailSevice  implements  UserDetailsService{

	@Autowired
	private  UserRepo userRepo;
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Users user=   userRepo.findByUsername(username);
		if( user==null) {
			System.out.println("User not foud");
			throw new UsernameNotFoundException("User not found");
		}
		return new UserPrincipal(user);
	}

}
