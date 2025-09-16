package com.action;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.dao.Userdao;
import com.model.User;
import com.opensymphony.xwork2.ActionSupport;

public class SignUpAction extends ActionSupport{
	private User user;
	private String message;
	private Userdao userdao = new Userdao();
	private String redirectUrl;
	
	public void validate() {
		System.out.println("validate");
		if (user == null) {
	        addFieldError("user", "User data is missing");
	        return;
	    }
		String username= user.getUsername();
		String password = user.getPassword();
		String email = user.getEmail();
		String phone = user.getPhone();
		
		if(username==null || username.trim().isEmpty()) addFieldError("user.username", "username should not be empty");
		if(password==null || password.trim().isEmpty()) addFieldError("user.password", "password should not be empty");
		if(email==null|| email.trim().isEmpty()) {
			addFieldError("user.email", "email should not be empty");
		}else {
			 String emailPattern = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
	            Pattern pattern = Pattern.compile(emailPattern);
	            Matcher matcher = pattern.matcher(user.getEmail());

	            if (!matcher.matches()) {
	                addFieldError("user.email", "Invalid email format");
	            }
		}
		if(phone==null || phone.trim().isEmpty()) addFieldError("user.phone", "phone no is required");
		if(hasFieldErrors()) return;
		if(!hasFieldErrors()) {
			
			if(userdao.userExist(username, email)) {
				this.setMessage("user already exist");
				return;
			}
		}
	}
	
	public String execute() {
		user.setRole("user");
		System.out.println(user.getEmail() + "  -----" + user.getUsername());
		Boolean res = userdao.createUser(user.getUsername(), user.getPassword(), user.getEmail(), user.getPhone(),user.getRole());
		if(res) {
			this.setMessage("Sign up successful!"); 
            this.setRedirectUrl("login.action"); 
			return "success";
		}
		this.setMessage("Failed to create user."); 
        this.setRedirectUrl("demo.action"); 
		return "failure";
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getRedirectUrl() {
		return redirectUrl;
	}

	public void setRedirectUrl(String redirectUrl) {
		this.redirectUrl = redirectUrl;
	}
}
