package dev.matheus.security;

import dev.matheus.exceptions.ResourceNotFoundException;
import dev.matheus.repository.UserRepository;
import io.micrometer.common.lang.NonNull;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository repository;

    public UserDetailsServiceImpl(UserRepository repository) {
        this.repository = repository;
    }

    @Override
    public UserDetails loadUserByUsername(@NonNull String email) {
        UserDetails user = repository.findByEmail(email);
        if(user == null) {
            throw new ResourceNotFoundException("Usuário não encontrado com o e-mail: " + email);
        }
        return user;
    }
}