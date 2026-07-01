package com.demo.student.blog.Service.Impl;

import com.demo.student.blog.Dto.Request.SignInRequestDTO;
import com.demo.student.blog.Dto.Request.SignUpRequestDTO;
import com.demo.student.blog.Dto.Response.AuthResponseDTO;
import com.demo.student.blog.Entity.User;
import com.demo.student.blog.Repository.UserRepository;
import com.demo.student.blog.Security.JwtUtil;
import com.demo.student.blog.Service.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    @Override
    public AuthResponseDTO signUp(SignUpRequestDTO signUpRequestDTO) {
        if(userRepository.existsByEmail(signUpRequestDTO.getEmail())){
            throw new RuntimeException("Email already exist");
        }
        User user=new User();
        user.setName(signUpRequestDTO.getName());
        user.setEmail(signUpRequestDTO.getEmail());
        user.setPassword(passwordEncoder.encode(signUpRequestDTO.getPassword()));
        userRepository.save(user);

        String token= jwtUtil.generateToken(signUpRequestDTO.getEmail());

        AuthResponseDTO responseDTO = new AuthResponseDTO();
        responseDTO.setEmail(user.getEmail());
        responseDTO.setToken(token);

        return responseDTO;
    }




    @Override
    public AuthResponseDTO signIn(SignInRequestDTO signInRequestDTO) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                signInRequestDTO.getEmail(),
                signInRequestDTO.getPassword()
        ));
        User user=userRepository.findByEmail(signInRequestDTO.getEmail())
                .orElseThrow(()->new RuntimeException("No account found with this email"));

        String token= jwtUtil.generateToken(signInRequestDTO.getEmail());

        AuthResponseDTO responseDTO = new AuthResponseDTO();
        responseDTO.setEmail(user.getEmail());
        responseDTO.setToken(token);

        return responseDTO;
    }
}
