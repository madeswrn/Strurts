package com.action;

import java.io.BufferedReader;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts2.ServletActionContext;
import org.apache.struts2.interceptor.SessionAware;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.dao.Userdao;
import com.google.gson.Gson;
import com.model.User;
import com.opensymphony.xwork2.ActionSupport;

public class LoginAction  extends ActionSupport implements SessionAware{
	
private String email;
private String password;
public Userdao userdao = new Userdao();
private String message;
private String redirectUrl;
private Map<String , Object> session;

//public void validate() {
//
//	if(getEmail()==null || getEmail().trim().isEmpty()) {
//		addFieldError(email, "email should not be empty");
//	}
//	if(getPassword()==null || getPassword().trim().isEmpty()) {
//		addFieldError(password , "password  should not be empty");
//	}
//};

public String execute() {
	 HttpServletRequest request = ServletActionContext.getRequest();

	    StringBuilder jsonBuilder = new StringBuilder();
	    try {
	    BufferedReader reader = request.getReader();
	    String line;
	    while ((line = reader.readLine()) != null) {
	        jsonBuilder.append(line);
	    }
	    }catch(Exception e) {
	    	e.printStackTrace();
	    }
	    String json = jsonBuilder.toString();

	    if (!json.isEmpty()) {
	        Gson gson = new Gson();
	        User user = gson.fromJson(json, User.class);

	        // Set properties manually
	        this.setEmail(user.getEmail());
	        this.setPassword(user.getPassword());
	    }
	System.out.println(email);
	System.out.println(password);

	User user;
	user =userdao.findUserByEmail(getEmail());
	if(user==null) {
		setMessage("please sign up to continue");
		return "failure";
	}
	if(!password.equals(user.getPassword())) {
		setMessage("incorrect password");
		return "failure";
	}
	//session.put("user", user);
	 try {
         
         Algorithm algorithm = Algorithm.HMAC256("madesh");
         String jwtToken = JWT.create()
             .withClaim("email", user.getEmail())
             .withClaim("id", user.getUser_id())
             .withClaim("username", user.getUsername())
             .withClaim("phone",user.getPhone())
             .withClaim("role",user.getRole())
             .sign(algorithm);
         System.out.println("JWT---");
         System.out.println(jwtToken);
         setRedirectUrl("home");
         session.put("jwt_token", jwtToken);
         
     } catch (Exception e) {
         e.printStackTrace();
         setMessage("Failed to generate token.");
         return "failure";
     }
	
	setRedirectUrl("home");
	
	return "success";
}


public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email=email;
}
public String getPassword() {
	return password;
}
public void setPassword(String password) {
	this.password = password;
}

public String getMessage() {
	return message;
}

public void setMessage(String message) {
	this.message = message;
}

@Override
public void setSession(Map<String, Object> session) {
	this.session = session;
	
}

public String getRedirectUrl() {
	return redirectUrl;
}

public void setRedirectUrl(String redirectUrl) {
	this.redirectUrl = redirectUrl;
}


}
