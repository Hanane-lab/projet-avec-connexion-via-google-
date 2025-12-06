package ma.ensaf.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ma.ensaf.entity.User;
import ma.ensaf.service.UserService;

@RestController
@RequestMapping("/auth")
@CrossOrigin("*")
public class AuthController {

    private  UserService service;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user){
        User u = service.login(user.getEmail(), user.getPassword());
        if(u == null) return ResponseEntity.badRequest().body("Invalid");
        return ResponseEntity.ok(u);
    }

    @GetMapping("/google/success")
    public String googleSuccess(){
        return "Login with Google OK";
    }
}

