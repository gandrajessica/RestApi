package com.nt.services;

import java.util.List;
import java.util.Optional;

import com.nt.Entity.User;



public interface UserService {
 
	public User createUser(User user);
	
	public List<User> getAllUser();
	
	public Optional<User> getUserDetails(int id);
	
	public User updateUserDetails(int id ,User user);
	
	public void deleteUser(int id);
}
