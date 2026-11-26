package com.exam;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class RegistrationApp {

    public static void main(String[] args) {
        SpringApplication.run(RegistrationApp.class, args);
    }

    @PostMapping("/register")
    public String handleRegistration(
            @RequestParam String studentName,
            @RequestParam String rollNumber,
            @RequestParam String email,
            @RequestParam String course) {
        return "<h2>Registration Successful!</h2>"
             + "<p><b>Name:</b> " + studentName + "</p>"
             + "<p><b>Roll Number:</b> " + rollNumber + "</p>"
             + "<p><b>Email:</b> " + email + "</p>"
             + "<p><b>Course:</b> " + course + "</p>"
             + "<br><a href='/'>Go Back</a>";
    }
}