package dev.matheus.security;

import dev.matheus.dto.Register;
import dev.matheus.exceptions.BusinessException;
import dev.matheus.model.Users;
import dev.matheus.model.enums.UserRole;
import dev.matheus.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public void register(Register dto) {
        if (userRepository.findByEmail(dto.email()) != null) {
            throw new BusinessException("Email já está em uso, tente novamente.");
        }
        String encryptedPassword = passwordEncoder.encode(dto.password());
        Users newUser = new Users(null, dto.username(), dto.email(), encryptedPassword, UserRole.USER);
        userRepository.save(newUser);
    }
}
