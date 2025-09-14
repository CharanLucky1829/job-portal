package com.job_portal.DTO;

public class LoginRequestDTO {
    public String UserEmail;
    public  String password;

    public LoginRequestDTO(){}
    public LoginRequestDTO(String userEmail,String password){
        this.UserEmail=userEmail;
        this.password=password;
    }
}
