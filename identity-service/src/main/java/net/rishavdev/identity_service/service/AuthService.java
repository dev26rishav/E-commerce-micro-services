package net.rishavdev.identity_service.service;

import jakarta.servlet.http.HttpServletResponse;
import net.rishavdev.identity_service.dto.AuthRequest;
import net.rishavdev.identity_service.dto.SignUpRequest;
import net.rishavdev.identity_service.entity.UserCredential;

public interface AuthService {
    String saveUser(SignUpRequest userCredential);
    String generateToken(AuthRequest authRequest, HttpServletResponse response);
    void validateToken(String token);
}
