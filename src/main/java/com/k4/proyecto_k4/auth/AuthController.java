package com.k4.proyecto_k4.auth;

import com.k4.proyecto_k4.config.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {
    private final JwtService jwtService;

    //POST http://localhost:8080/auth/login
    //Body: { "username": "John", "password": "0722" }
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody LoginRequest request){
        if(request.username().equals("John")
                && request.password().equals("0722")){
            String token=jwtService.generateToken(request.username());
            return Map.of("token", token);
        }
        throw new RuntimeException("Credenciales invalidas!");
    }
}
