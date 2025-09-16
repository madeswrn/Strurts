package com.interceptor; // Or an appropriate package for your interceptors

import com.opensymphony.xwork2.ActionInvocation;
import com.opensymphony.xwork2.interceptor.Interceptor;
import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import java.util.Map;

public class JwtAuthInterceptor implements Interceptor {

    private static final String SECRET_KEY = "madesh"; // Use the same key as LoginAction

    @Override
    public void init() {}

    @Override
    public void destroy() {}

    @Override
    public String intercept(ActionInvocation invocation) throws Exception {
        Map<String, Object> session = invocation.getInvocationContext().getSession();
        String jwtToken = (String) session.get("jwt_token");

        if (jwtToken == null) {
            System.out.println("No JWT token found in session.");
            return "login"; 
        }

        try {
          
            Algorithm algorithm = Algorithm.HMAC256(SECRET_KEY);
            JWTVerifier verifier = JWT.require(algorithm).build();
            DecodedJWT jwt = verifier.verify(jwtToken);
            
            
            String userEmail = jwt.getClaim("email").asString();
            Integer userId = jwt.getClaim("id").asInt();
            
         
            
            System.out.println("JWT token is valid. User: " + userEmail);
            
           
            return invocation.invoke();

        } catch (JWTVerificationException exception){
            
            System.out.println("JWT token validation failed: " + exception.getMessage());
           
            session.remove("jwt_token");
            return "login"; 
        }
    }
}