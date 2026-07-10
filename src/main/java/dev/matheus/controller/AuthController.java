package dev.matheus.controller;

import dev.matheus.doc.AuthControllerDoc;
import dev.matheus.dto.LoginRequest;
import dev.matheus.dto.LoginResponse;
import dev.matheus.dto.Register;
import dev.matheus.dto.UserResponse;
import dev.matheus.mapper.UserMapper;
import dev.matheus.model.Users;
import dev.matheus.security.AuthService;
import dev.matheus.security.JwtService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")

public class AuthController implements AuthControllerDoc {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final AuthService authService;
    private final UserMapper userMapper;

    public AuthController(AuthenticationManager authenticationManager, JwtService jwtService,
                          AuthService authService, UserMapper userMapper) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.authService = authService;
        this.userMapper = userMapper;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody @Valid LoginRequest request) {
        var usernamePassword = new UsernamePasswordAuthenticationToken(request.email(), request.password());
        var auth = this.authenticationManager.authenticate(usernamePassword);
        var user = (Users) auth.getPrincipal();
        var token = jwtService.generateToken(user);
        return ResponseEntity.ok(new LoginResponse(token));
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody @Valid Register dto) {
        authService.register(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body("Usuário registrado com sucesso.");
    }

    @GetMapping("/me")
    public ResponseEntity<UserResponse> me(@AuthenticationPrincipal Users user) {
        return ResponseEntity.ok(userMapper.convertToResponseToDto(user));
    }
}
