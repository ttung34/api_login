package org.example.test.repository;

import org.example.test.model.user.UserModel;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;


public interface UserRepository  extends MongoRepository<UserModel, String> {
    Optional<UserModel> findByUsername(String username);

    Boolean existsByUsername(String username);
    Boolean existsByEmail(String email);
}
