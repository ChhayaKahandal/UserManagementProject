package com.mvc.service;

import java.util.List;

import com.mvc.model.User;

public interface UserServiceI 
{
	//save user
		public boolean saveUser(User user);
		
		//get list of all user
		public List<User> getAllUser();
		
		//get single user
		public User getUser(Integer userId);
		
		//softdelete user
		public boolean softdeleteUser(Integer userId);

}
