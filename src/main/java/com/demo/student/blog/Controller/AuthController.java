package com.demo.student.blog.Controller;

import com.demo.student.blog.Dto.Request.SignInRequestDTO;
import com.demo.student.blog.Dto.Request.SignUpRequestDTO;
import com.demo.student.blog.Dto.Response.AuthResponseDTO;
import com.demo.student.blog.Service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponseDTO> signUp(@Valid @RequestBody SignUpRequestDTO signUpRequestDTO){
        return ResponseEntity.ok(authService.signUp(signUpRequestDTO));
    }

    @PostMapping("/signin")
    public ResponseEntity<AuthResponseDTO> signIn(@Valid @RequestBody SignInRequestDTO signInRequestDTO){
        return ResponseEntity.ok(authService.signIn(signInRequestDTO));
    }
    @GetMapping("/test")
    public String test(){
        return "Testing API and Security Filter";
    }
}
