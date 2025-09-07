package com.amrit.SpringSecurity.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @GetMapping("/public")
    public String publicMethod() {
        return "Hello User" ;
    }

    @GetMapping("/private")
//    @PreAuthorize(value = "hasRole('ADMIN')")
    public String securedMethod() {
        return "Hello Admin";
    }
}
