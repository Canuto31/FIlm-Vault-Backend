package com.filmvault.miapi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.filmvault.miapi.models.User;

public interface UserRepository extends JpaRepository<User, Long> {
    
    default User create(User user) {
        return save(user);
    }
}
