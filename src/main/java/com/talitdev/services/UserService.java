package com.talitdev.services;

import com.talitdev.entities.User;
import com.talitdev.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private final UserRepository repository;

    public UserService(UserRepository repository){
        this.repository= repository;
    }

    @Transactional(readOnly = true)
    public List<User> findAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public User findById(Long id) {
        Optional<User> userData = repository.findById(id);
        return userData.orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
    }

    public User insert(User obj) {
        return repository.save(obj);
    }

    public void delete(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("ID não pode ser nulo");
        }
        repository.deleteById(id);
    }

    public User update(Long id, User obj) {
        if (id == null) {
            throw new IllegalArgumentException("ID não pode ser nulo");
        }

        User entity = repository.getReferenceById(id);
        updateData(entity, obj);
        return repository.save(entity);
    }

    private void updateData(User entity, User obj) {
        entity.setName(obj.getName());
        entity.setEmail(obj.getEmail());
        entity.setPhone(obj.getPhone());
    }
}
