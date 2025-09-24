package com.mvc.configMail;

public class EmailDto
{
       private Integer id;
       private String to;
       private String from;
       private String subject;
       private String text;
       
       
       
	   @Override
	public String toString() {
		return "EmailDto [id=" + id + ", to=" + to + ", from=" + from + ", subject=" + subject + ", text=" + text + "]";
	}



	   public Integer getId() {
		return id;
	}



	   public void setId(Integer id) {
		   this.id = id;
	   }



	   public String getTo() {
		   return to;
	   }



	   public void setTo(String to) {
		   this.to = to;
	   }



	   public String getFrom() {
		   return from;
	   }



	   public void setFrom(String from) {
		   this.from = from;
	   }



	   public String getSubject() {
		   return subject;
	   }



	   public void setSubject(String subject) {
		   this.subject = subject;
	   }



	   public String getText() {
		   return text;
	   }



	   public void setText(String text) {
		   this.text = text;
	   }



	   public EmailDto() {
		super();
		// TODO Auto-generated constructor stub
	}



	   public EmailDto(Integer id, String to, String from, String subject, String text) {
		super();
		this.id = id;
		this.to = to;
		this.from = from;
		this.subject = subject;
		this.text = text;
	   }
}
