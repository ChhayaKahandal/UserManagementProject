package com.mvc.controller.mail;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.mvc.configMail.EmailDto;
import com.mvc.configMail.GmailConfig;
import com.mvc.properties.ApplicationProp;



@Controller
public class EmailController
{
	@Autowired
	private GmailConfig config;
	
	@Autowired
	private ApplicationProp appProp;
	
	
	@GetMapping("/sendMail")
	public String loadmail(Model model)
	{
		EmailDto mail=new EmailDto();
		model.addAttribute("mail", mail);
		return "mails";//"mails" is jsp page.
	}
	
	
	@PostMapping("/email")
	public String saveMail(EmailDto mail,Model model)
	{
		
		Map<String, String> message = appProp.getMessage();
		boolean sendMail = config.sendMail(mail.getTo(), mail.getFrom(),mail.getSubject(), mail.getText());
		if(sendMail)
		{
			model.addAttribute("SUCCESS", message.get("sendMailSuccess"));
		}
		else
		{
			model.addAttribute("FAIL", message.get("sendMailFail"));
		}
		return "mailstatus";//mailstatus is jsp page.
		
	}

}
