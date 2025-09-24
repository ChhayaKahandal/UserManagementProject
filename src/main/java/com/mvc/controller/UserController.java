package com.mvc.controller;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.mvc.constant.UserConstant;
import com.mvc.model.User;
import com.mvc.properties.ApplicationProp;
import com.mvc.service.UserServiceI;

@Controller
public class UserController
{
	@Autowired
	 private UserServiceI userService;
	
	
	@Autowired
	private ApplicationProp appProp;
	
	
	@GetMapping("/user")
    public String showForm(Model model) 
	{
		User user=new User();
        model.addAttribute("user", user);
        return "user-form"; // resolves to /WEB-INF/views/user-form.jsp
    }
	
	@PostMapping("/saveUser")
	public String saveUser(User user,Model model)
	{
		
		Map<String,String>message =appProp.getMessage();
		boolean saveUser=userService.saveUser(user);
		if(saveUser)
		{
			model.addAttribute("SUCCESS",message.get("saveSuccess"));
		}
		else
		{
			model.addAttribute("FAIL",message.get("saveFail"));
		}
		return "user-form";
		
	}
	
	  
	@GetMapping("/viewAlluser")
	public String  viewAllUsers(Model model)
	{
		List<User> allUser=userService.getAllUser();
		List<User> collect=allUser.stream().filter(user->user.getIsActive()==UserConstant.isActiveTrue).collect(Collectors.toList());
		//je record softdelete kelele nhi tech record return kr.
		model.addAttribute("contact", collect);
		return "contacts";//contacts is jsp page
		
	}
	
	@GetMapping("/edit")
	public String editUser(@RequestParam("userId") Integer userId,Model model)
	{
		User user = userService.getUser(userId);
		model.addAttribute("user", user);
		return "user-form";
		
	}
	
	
	@GetMapping("/delete")
	public String deleteUser(@RequestParam("userid") Integer userid,Model model)
	{
		 userService.softdeleteUser(userid);
		
		return "redirect:viewAlluser";//user delete jhalyanntr aplyla te apoap "viewAllUser" page var redirect karel ani tyavr aplyala fct je record present ahet tech distil.
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
