package com.example.movie.Services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.converter.UserConvertor;
import com.example.entities.User;
import com.example.exceptions.UserExist;
import com.example.movie.Repository.UserRepository;
import com.example.movie.request.UserRequest;

@Service
public class UserService {

	 @Autowired
	 UserRepository userRepository;
	 
	 @Autowired
	 private PasswordEncoder passwordEncode;
	 
	 public String addUser(UserRequest userRequest) {
		 Optional<User> users = userRepository.findByEmailId(userRequest.getEmailId());
		 if(users.isPresent()) {
			 throw new UserExist();
		 }
		 
		 User user = UserConvertor.userDtoToUser(userRequest, passwordEncoder.encode("1234"));
		 UserRepository.save(user);
		 return "User Saved Sucessfully";
	 }
}
