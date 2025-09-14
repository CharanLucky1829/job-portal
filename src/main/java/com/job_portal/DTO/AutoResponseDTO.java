package com.job_portal.DTO;

public class AutoResponseDTO {
    public String token;
    public String message;

    public AutoResponseDTO(){}
    public  AutoResponseDTO(String token,String message){
        this.token=token;
        this.message=message;
    }
}
