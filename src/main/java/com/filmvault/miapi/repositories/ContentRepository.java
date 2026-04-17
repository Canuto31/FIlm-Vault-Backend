package com.filmvault.miapi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.filmvault.miapi.models.Content;

public interface ContentRepository extends JpaRepository<Content, Long> {
    
    default Content create(Content content) {
        return save(content);
    }
}
