package com.k4.proyecto_k4.auth;

//Cuerpo JSON del login: { "username": "John", "password": "0722" }
public record LoginRequest(String username, String password) {
}
