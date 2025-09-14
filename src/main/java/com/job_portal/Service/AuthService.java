package com.job_portal.Service;

import org.springframework.security.authentication.BadCredentialsException;
import com.job_portal.DTO.UserDTO;
import com.job_portal.Entity.User;
import com.job_portal.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.csrf.CsrfException;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authmanager;

    public User register(UserDTO dto){
        User user=new User();

        user.setUserName(dto.userName);
        user.setEmail(dto.userEmail);
        user.setPassword(passwordEncoder.encode(dto.password));
        user.setRole(dto.role);

        return userRepo.save(user);
    }

    public User login(String userName, String password) {
        User user = userRepo.findByUserName(userName)
                .orElseThrow(() -> new BadCredentialsException("Invalid Username or Password"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new BadCredentialsException("Invalid Username or Password");
        }

        return user;
    }

}
