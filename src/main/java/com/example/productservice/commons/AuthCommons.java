package com.example.productservice.commons;

import com.example.productservice.dtos.UserDto;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class AuthCommons {

    private  static RestTemplate restTemplate;

    public AuthCommons(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }


    public static boolean validateToken(String tokenValue) { // making this static as to call from controller without injecting it there
        // now if we make this method static then we cannot access non static variables like rest template
        // so we will make rest template also static


        UserDto userDto = restTemplate.getForObject("http://localhost:8080/users/validate/" + tokenValue,
                UserDto.class);

        if (userDto == null) {
            //Invalid token
            return false;
        }

        return true;
    }
}


/*
we have created this in the commons package as validating token can be a common functionality and if we add this
in the existing services then it violates the OCP.
Also when we make a call to validate token from product service to user controller we need to capture the response
and the user controller responds in the form of userDto so we need to create the same here to capture the response
At last this is a basic validation, we can add up more functionality to this by checking the RBAC/role based access

so lets say we capture List of roles too, then we can check here if the userDto.getRoles contains may be Admin and
and if not we can return Unauthorized access...
 */