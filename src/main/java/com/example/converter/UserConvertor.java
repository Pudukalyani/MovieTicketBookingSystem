package com.example.converter;

import com.example.entities.User;

public class UserConvertor {
	public static User userDToUser(UserRequest userRequest, String password) {
		  User user = User.builder()
				   .name(userRequest.getName())
				   .age(userRequest.getAge())
				   .address(userRequest.getAddress())
				   .gender(userRequest.getGender())
				   .mobileNo(userRequest.getMobileNo())
				   .roles(userRequest.getEmailId())
				   .password(password)
				   .build();
		  return user;
	}
	
	public static UserResponse userToUserDto(User user) {
		UserResponse userDto = UserResponse.builder()
				      .name(user.getName())
				      .age(user.getAge())
				      .address(user.getAddress())
				      .gender(user.getGender())
				      .build();
		return userDto;
	}

}
