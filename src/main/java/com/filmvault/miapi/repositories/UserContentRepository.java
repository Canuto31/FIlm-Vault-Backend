package com.filmvault.miapi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.filmvault.miapi.models.UserContent;

public interface UserContentRepository extends JpaRepository<UserContent, Long> {
    
    default UserContent create(UserContent userContent) {
        return save(userContent);
    }
}
