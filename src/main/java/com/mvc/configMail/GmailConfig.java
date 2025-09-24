package com.mvc.configMail;


import java.util.Properties;

import org.springframework.context.annotation.Configuration;

import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

@Configuration
public class GmailConfig
{
     public boolean sendMail(String to,String from,String subject,String text)
     {
    	 boolean mailStatus=false;//mail succesfully gela ki nhi te check krnysathi.
    	 //here we set mail provider property.
    	 Properties properties=new Properties();
    	 properties.put("mail.smtp.auth", true);
    	 properties.put("mail.smtp.port", "587");
    	 properties.put("mail.smtp.host", "smtp.gmail.com");
    	 properties.put("mail.smtp.starttls.enable", true);
    	 String username="chhayakahandal408@gmail.com";
    	 String password="fiiu nvse ynsw vyle";
    	 
    	 
    	 //we create session to make relation between client and server.and this is validate the mailprovider.
    	 Session instance=Session.getInstance(properties, new Authenticator() {
		 
    		 protected PasswordAuthentication getPasswordAuthentication()
    		 {
    			 return new jakarta.mail.PasswordAuthentication(username,password);
    		 }
    		 
    		 
    	 });
    	 
    	 
    	 
    	 
    	 
    	 
    	 try
    	 {
    		 //we set mimemessage to send mail.
    		 MimeMessage mimeMessage=new MimeMessage(instance);
    		 mimeMessage.setRecipient(Message.RecipientType.TO,new InternetAddress(to));
    		 mimeMessage.setFrom(new InternetAddress(from));
    		 mimeMessage.setSubject(subject);
    		 mimeMessage.setText(text);
    		 
    		 Transport.send(mimeMessage);
    		 mailStatus=true;//jar mail successfully send jhala tr tyach status true kra.
    		 
    		 
    	 }catch(Exception e)
    	 {
    		 e.printStackTrace();//nhitr exception throw kara
    	 }
    	
		return mailStatus ;//mailch status return kra.
    	 
     }
}
