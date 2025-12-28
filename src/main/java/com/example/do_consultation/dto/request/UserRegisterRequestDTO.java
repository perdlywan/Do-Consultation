package com.example.do_consultation.dto.request;

import com.example.do_consultation.enums.Role;
import lombok.*;

import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class UserRegisterRequestDTO {
    private String name;
    private String email;
    private String username;
    private String password;
    private Role role;
    private LocalDateTime createdDate;
    private String created_by;
    private LocalDateTime modifiedDate;
    private String modified_by;
}
