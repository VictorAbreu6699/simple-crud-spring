package com.victor.crud_pizzaria.business;

import com.victor.crud_pizzaria.infrastructure.entitys.User;
import com.victor.crud_pizzaria.infrastructure.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public void saveUser(User user){
        repository.saveAndFlush(user);
    }

    public User findByEmail(String email){
        // Busca o usuário por e-mail, se não encontrado dispara exception
        return repository.findByEmail(email).orElseThrow(
                () -> new RuntimeException("E-mail não encontrado")
        );
    }

    public User findById(Integer id){
        // Busca o usuário por id, se não encontrado dispara exception
        return repository.findById(id).orElseThrow(
                () -> new RuntimeException("Usuário não encontrado")
        );
    }

    public void deleteByEmail(String email)
    {
        repository.deleteByEmail(email);
    }

    public void updateUserByEmail(String email, User user){
        User userBeforeUpdate = findByEmail(email);
        User userAfterUpdated = User.builder()
                .email(email)
                .name(user.getName() != null ? user.getName() : userBeforeUpdate.getName())
                .id(userBeforeUpdate.getId())
                .build();

        repository.saveAndFlush(userAfterUpdated);
    }

    public void updateUserById(Integer id, User user){
        User userBeforeUpdate = findById(id);
        User userAfterUpdated = User.builder()
                .email(user.getEmail() != null ? user.getEmail() : userBeforeUpdate.getEmail())
                .name(user.getName() != null ? user.getName() : userBeforeUpdate.getName())
                .id(id)
                .build();

        repository.saveAndFlush(userAfterUpdated);
    }
}
