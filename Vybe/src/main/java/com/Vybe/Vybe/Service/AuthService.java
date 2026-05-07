package com.Vybe.Vybe.Service;



import com.Vybe.Vybe.bean.LoginRequest;
import com.Vybe.Vybe.bean.RegisterRequest;
import com.Vybe.Vybe.bean.UserRequest;

public interface AuthService {
	UserRequest  register(RegisterRequest request);
	UserRequest  login(LoginRequest request);
}