package com.victor.crud_pizzaria.infrastructure.repository;

import com.victor.crud_pizzaria.infrastructure.entitys.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {

    public Optional<User> findByEmail(String email);

    public void deleteByEmail(String email);

}
