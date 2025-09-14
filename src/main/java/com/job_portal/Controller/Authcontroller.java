package com.job_portal.Controller;

import com.job_portal.DTO.LoginRequestDTO;
import com.job_portal.DTO.UserDTO;
import com.job_portal.Entity.User;
import com.job_portal.Service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/auth")
public class Authcontroller {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<User>register(@RequestBody UserDTO dto){
        return ResponseEntity.ok(authService.register(dto));
    }

    @PostMapping("/login")
    public ResponseEntity<User>login(@RequestParam String userName ,@RequestParam String password){
        return ResponseEntity.ok(authService.login(userName, password));
    }

}
