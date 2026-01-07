package com.example.do_consultation.dto.request;

import com.example.do_consultation.enums.Role;
import lombok.Data;

@Data
public class UserRegisterRequestDTO {
    private String name;
    private String email;
    private String username;
    private String password;
}
