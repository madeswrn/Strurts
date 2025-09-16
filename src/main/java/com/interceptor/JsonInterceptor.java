package com.interceptor;

import com.action.SignUpAction;
import com.google.gson.Gson;
import com.opensymphony.xwork2.ActionInvocation;
import com.opensymphony.xwork2.interceptor.AbstractInterceptor;
import com.model.*;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;
import java.io.BufferedReader;

public class JsonInterceptor extends AbstractInterceptor {

    @Override
    public String intercept(ActionInvocation invocation) throws Exception {
        HttpServletRequest request = ServletActionContext.getRequest();

        // Read raw JSON from request body
        StringBuilder jsonBuilder = new StringBuilder();
        BufferedReader reader = request.getReader();
        String line;
        while ((line = reader.readLine()) != null) {
            jsonBuilder.append(line);
        }
        String json = jsonBuilder.toString();

        if (!json.isEmpty()) {
            // Parse JSON to User object (assuming your action has setUser method)
            Gson gson = new Gson();
            User user = gson.fromJson(json, User.class);

            Object action = invocation.getAction();
            if (action instanceof SignUpAction) {
                ((SignUpAction) action).setUser(user);
            }
        }

        return invocation.invoke();
    }
}
