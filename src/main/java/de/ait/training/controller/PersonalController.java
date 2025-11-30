package de.ait.training.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class PersonalController {

    @GetMapping("/public/hello")
    public String publicHello(){
        return "Привет, я публичный api, доступный без логина !";
    }

    @GetMapping("/user/hello")
    public String userHello(Authentication authentication){
        return "Привет, " + authentication.getName() + " Это api для USER или ADMIN";
    }

    @GetMapping("/admin/hello")
    public String adminHello(Authentication authentication){
        return "Привет, " + authentication.getName() + " Это api для ADMIN";
    }

    @GetMapping("/manager/hello")
    public String managerHello(Authentication authentication){
        return "Здравствуйте, менеджер " + authentication.getName();
    }


   
}





