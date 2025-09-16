package com.interceptor;

import java.util.Map;

import com.opensymphony.xwork2.ActionContext;
import com.opensymphony.xwork2.ActionInvocation;
import com.opensymphony.xwork2.interceptor.Interceptor;
import com.model.User;;


public class AuthorizationInterceptor  implements Interceptor{

	@Override
	public void destroy() {
		// TODO Auto-generated method stub
	}

	@Override
	public void init() {
		// TODO Auto-generated method stub
	}

	@Override
	public String intercept(ActionInvocation invocation) throws Exception {
		Map<String , Object> session  = ActionContext.getContext().getSession();
		User user = (User) session.get("user");
		if(user==null) return "login";
		boolean res = user.getRole().equals("admin");
		if(!res) return "failure";
		return invocation.invoke();
	}

}
