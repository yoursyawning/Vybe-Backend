package com.Vybe.Vybe.bean;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginRequest {
    @NotBlank(message = "Email is Required")
	private String email;
	
    @NotBlank(message = "Password is Required")
	private String password;
}
