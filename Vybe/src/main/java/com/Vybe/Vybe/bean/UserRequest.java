package com.Vybe.Vybe.bean;


import com.Vybe.Vybe.entity.Role;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserRequest {
    private Long id;
    private String username;
    private String email;
    private String phone;
    private String profilePicture;
    private String token;       
    private Role role;
   
}