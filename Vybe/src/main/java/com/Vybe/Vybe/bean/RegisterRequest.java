package com.Vybe.Vybe.bean;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {
	
	@NotBlank(message = "Username is Required")
	private String username;
	
	@NotBlank(message = "Passowrd is Required")
	private String password;

	@NotBlank(message = "Email is Required")
	@Email(message = "Email is Required")
	private String email;
	
	@NotBlank(message = "Phone is Required")
	private String phone;
	
	
	private String role;
}
