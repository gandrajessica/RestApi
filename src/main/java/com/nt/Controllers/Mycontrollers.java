package com.nt.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.nt.services.UserService;

import com.nt.Entity.User;
@RestController
public class Mycontrollers {

	@Autowired
	private UserService userservice;
	
	@PostMapping("/adduser")
	public User addUserDetails(@RequestBody User user)
	{
		return userservice.createUser(user);
	}
	@GetMapping("/gettuser")
	public List<User> getAllUserDetails(){
		return userservice.getAllUser();
	}
	
	@GetMapping("/user/{id}")
		public ResponseEntity<User> getUserDetails(@PathVariable int id){
			User user=userservice.getUserDetails(id).orElse(null);
			if(user!=null) {
				return ResponseEntity.ok().body(user);
			}
			else {
				return ResponseEntity.notFound().build();
			}
	}
			@PutMapping("/user{id}")
			public ResponseEntity<User> updateUserDetails(@PathVariable int id,@RequestBody User user){
				User updatedUser=userservice.updateUserDetails(id,user);
				if(updatedUser!=null) {
					return ResponseEntity.ok(updatedUser);
					}
				else {
					return ResponseEntity.notFound().build();
				}
			}
			@DeleteMapping("/User{id}")
			public ResponseEntity<User> deleteUser(@PathVariable int id){
				userservice.deleteUser(id);
				return ResponseEntity.noContent().build();
			}
		}
	

