package com.gl.user.service.service;

import com.gl.user.service.exception.GlobalException;
import com.gl.user.service.model.User;
import com.gl.user.service.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository repo;
    private final PasswordEncoder encoder;

    public UserService(UserRepository repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    public User registerUser(User user) {
		 
	    if ( repo.findByUsername(user.getUsername()).isPresent()) {
	        throw new GlobalException("user already exist");
	    }
	
	 
	
			 user.setPassword(encoder.encode(user.getPassword()));
			 user.setRole("user");
	
           return repo.save(user);
	 
	 
	 
	  }

    public Optional<User> findByUsername(String username) {
        return repo.findByUsername(username);
    }

    public Optional<User> findByEmail(String email) {
        return repo.findByEmail(email);
    }
}
