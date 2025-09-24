package com.mvc.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mvc.constant.UserConstant;
import com.mvc.model.User;
import com.mvc.repository.UserRepo;

@Service
public class UserServiceImpl implements UserServiceI
{

	@Autowired
	private UserRepo userrepo;
	
	
	@Override
	public boolean saveUser(User user)
	{
		user.setIsActive(UserConstant.isActiveTrue);//userConstant is class
		User newUser=userrepo.save(user);
		if(newUser!=null && newUser.getUserId()!=null)
		{
			return true;
		}
		return false;
	}

	@Override
	public List<User> getAllUser()
	{
		
		return userrepo.findAll();
	}

	@Override
	public User getUser(Integer userId) 
	{
		Optional<User> userById = userrepo.findById(userId);
		if(userById.isPresent())
		{
			return userById.get();
		}
		return null;
	}

	@Override
	public boolean softdeleteUser(Integer userId) 
	{
		Optional<User> userbyId = userrepo.findById(userId);
		if(userbyId.isPresent())
		{
			
			User user2 = userbyId.get();
			user2.setIsActive(UserConstant.isActiveFalse);
			userrepo.save(user2);
			return true;
		}
		return false;
	}

}

