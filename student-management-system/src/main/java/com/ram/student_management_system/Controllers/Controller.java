package com.ram.student_management_system.Controllers;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ram.student_management_system.Entity.UserEntity;
import com.ram.student_management_system.Exceptionhandling.ResourceNotFoundException;
import com.ram.student_management_system.Repository.UserIRepository;

@RestController
@RequestMapping("/api/Users")
public class Controller {
	@Autowired
 private UserIRepository userRepository;
	//Get allvalues
	@GetMapping
	public List<UserEntity> getAllUsers() {
	    return userRepository.findAll();
	}
	
	//Create values
	@PostMapping
	public UserEntity createUser(@RequestBody UserEntity user) {
		return userRepository.save(user);
	}
	
	//Get particular value
	@GetMapping("/{id}")
	public UserEntity getuserbyid(@PathVariable Long id) {
		return userRepository.findById(id).orElseThrow(()-> new  ResourceNotFoundException("User not found with this id:"+id));
	}
	
	//Update values
	@PutMapping("/{id}")
	public UserEntity updatevalue(@PathVariable Long id,@RequestBody UserEntity user) {
	 UserEntity UserData = userRepository.findById(id).orElseThrow(()-> new  ResourceNotFoundException("User not found with this id:"+id));
	 UserData.setEmail(user.getEmail());
	 UserData.setName(user.getName());
	 return userRepository.save(UserData);
	}
	
	//Delete values
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteuser(@PathVariable Long id) {
         UserEntity UserData = userRepository.findById(id).orElseThrow(()-> new  ResourceNotFoundException("User not found with this id:"+id));
	userRepository.delete(UserData);
	return ResponseEntity.ok().build();
	}
	
}
