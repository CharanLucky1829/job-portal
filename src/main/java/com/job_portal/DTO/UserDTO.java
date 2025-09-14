package com.job_portal.DTO;

import com.job_portal.Enum.Role;

public class UserDTO {
    public String userName;
    public String userEmail;
    public String password;
    public Role role;

    public UserDTO(){}
    public UserDTO(String userName, String UserEmail,String password,Role role){
        this.userName=userName;
        this.userEmail=userEmail;
        this.password=password;
        this.role=role;
    }
}
