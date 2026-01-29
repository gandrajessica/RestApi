package com.nt.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.Repository.UserRepository;


import com.nt.Entity.User;

@Service
public class UserServiceImpl implements UserService{

		@Autowired
		private UserRepository userRepository;
		
		@Override
		public User createUser(User user) {
			return userRepository.save(user);
		}
		@Override
		public Optional<User> getUserDetails(int id)
		{
			return userRepository.findById(id);
		}
		@Override
		public User updateUserDetails(int id,User newUser) {
			User UserData=userRepository.findById(id).orElse(null);
			if(UserData!=null) {
				return userRepository.save(newUser);
			}
			else {
				throw new RuntimeException("user not found with id:"+id);
			}
		}
		@Override
		public void deleteUser(int id) {
			userRepository.deleteById(id);
		}
		@Override
		public List<User> getAllUser() {
			return userRepository.findAll();
		}
	
	}

