package dev.matheus.controller;

import dev.matheus.doc.UserControllerDoc;
import dev.matheus.dto.UserResponse;
import dev.matheus.mapper.UserMapper;
import dev.matheus.model.Users;
import dev.matheus.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/user")
public class UserController implements UserControllerDoc {

    private final UserService service;
    private final UserMapper mapper;

    public UserController(UserService service, UserMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<List<UserResponse>> findAll() {
        List<Users> users = service.findAll();
        return ResponseEntity.ok(users.stream()
                .map(mapper::convertToResponseToDto)
                .collect(Collectors.toList()));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<UserResponse> findById(@PathVariable Long id) {
        Users user = service.findById(id);
        return ResponseEntity.ok(mapper.convertToResponseToDto(user));
    }
}