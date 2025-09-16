package com.interceptor;

import com.opensymphony.xwork2.ActionInvocation;
import com.opensymphony.xwork2.interceptor.AbstractInterceptor;

import java.util.Map;

import com.opensymphony.xwork2.ActionContext;

public class RoleAuthorization extends AbstractInterceptor {

    @Override
    public String intercept(ActionInvocation invocation) throws Exception {
        Map<String, Object> session = ActionContext.getContext().getSession();
        Object user = session.get("user");

        if (user == null) {
            return "login"; 
        }

        return invocation.invoke(); 
    }
}
