package com.filmvault.miapi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.filmvault.miapi.models.Genre;

public interface GenreRepository extends JpaRepository<Genre, Long> {
    
    default Genre create(Genre genre) {
        return save(genre);
    }
}
