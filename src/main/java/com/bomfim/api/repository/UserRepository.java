package com.bomfim.api.repository;

import com.bomfim.api.domain.ContactEntity;
import com.bomfim.api.domain.EmailContactEntity;
import com.bomfim.api.domain.PhoneContactEntity;
import com.bomfim.api.domain.UserEntity;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public class UserRepository {

    private static final List<ContactEntity> contacts = List.of(new PhoneContactEntity("+55 11 98765-4321"),
            new EmailContactEntity("teste@mail.com"));

    private static final List<UserEntity> users = List.of(
            new UserEntity(UUID.randomUUID().toString(), "123456", "Joao", contacts),
            new UserEntity(UUID.randomUUID().toString(), "123456", "Lucas", contacts),
            new UserEntity(UUID.randomUUID().toString(), "888888", "Maria", contacts)
    );

    public List<UserEntity> findAll() {
        return users;
    }
}
