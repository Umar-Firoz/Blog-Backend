package com.demo.student.blog.Service;

import com.demo.student.blog.Dto.Request.SignInRequestDTO;
import com.demo.student.blog.Dto.Request.SignUpRequestDTO;
import com.demo.student.blog.Dto.Response.AuthResponseDTO;
import org.springframework.stereotype.Service;

public interface AuthService {
    AuthResponseDTO signUp(SignUpRequestDTO signUpRequestDTO);
    AuthResponseDTO signIn(SignInRequestDTO signInRequestDTO);
}
