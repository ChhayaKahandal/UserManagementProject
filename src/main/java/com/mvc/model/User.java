package com.mvc.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="USER_DETAILS")
public class User
{
	@Id
	@GeneratedValue
	private Integer userId;
	
	@Column(name="USERNAME") 
	private String userName;
	
	@Column(name="USEREMAIL") 
	private String userEmail;
	
	@Column(name="USERPHONE") 
	private Integer userPhone;
	
	@Column(name="CREATEDATE",updatable=false) 
	private LocalDate createDate;
	
	@Column(name="UPDATEDATE",insertable=false) 
	private LocalDate updateDate;
	
	@Column(name="ISACTIVE") 
	private Character isActive;//this is for sofdelete and hard delete cocept.

	public User(Integer userId, String userName, String userEmail, Integer userPhone, LocalDate createDate,
			LocalDate updateDate, Character isActive) {
		super();
		this.userId = userId;
		this.userName = userName;
		this.userEmail = userEmail;
		this.userPhone = userPhone;
		this.createDate = createDate;
		this.updateDate = updateDate;
		this.isActive = isActive;
	}

	public User() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getUserEmail() {
		return userEmail;
	}

	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}

	public Integer getUserPhone() {
		return userPhone;
	}

	public void setUserPhone(Integer userPhone) {
		this.userPhone = userPhone;
	}

	public LocalDate getCreateDate() {
		return createDate;
	}

	public void setCreateDate(LocalDate createDate) {
		this.createDate = createDate;
	}

	public LocalDate getUpdateDate() {
		return updateDate;
	}

	public void setUpdateDate(LocalDate updateDate) {
		this.updateDate = updateDate;
	}

	public Character getIsActive() {
		return isActive;
	}

	public void setIsActive(Character isActive) {
		this.isActive = isActive;
	}

	@Override
	public String toString() {
		return "User [userId=" + userId + ", userName=" + userName + ", userEmail=" + userEmail + ", userPhone="
				+ userPhone + ", createDate=" + createDate + ", updateDate=" + updateDate + ", isActive=" + isActive
				+ "]";
	}
			

}
