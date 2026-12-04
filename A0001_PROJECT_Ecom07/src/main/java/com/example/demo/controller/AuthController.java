package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.AuthRequest;
import com.example.demo.utill.JWTUtill;

@RestController
public class AuthController {

	@Autowired
	JWTUtill jwtUtill;
	
	@Autowired
	AuthenticationManager authenticationManager;

	@PostMapping("/authenticate")
	public String generateToken(@RequestBody AuthRequest authrequest) {
		try {
			authenticationManager.authenticate(
					new UsernamePasswordAuthenticationToken(authrequest.getUsername(), authrequest.getPassword())
			);
			return jwtUtill.generateToken(authrequest.getUsername());
//			return "JWT token";
		}catch(Exception e) {
			throw e;
		}
	}
}
