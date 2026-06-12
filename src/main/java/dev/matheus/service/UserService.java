package dev.matheus.service;

import dev.matheus.exceptions.ResourceNotFoundException;
import dev.matheus.model.Users;
import dev.matheus.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<Users> findAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Users findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado com o ID: " + id));
    }
}
