package com.filmvault.miapi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.filmvault.miapi.models.ContentGenre;
import com.filmvault.miapi.models.ContentGenreId;

public interface ContentGenreRepository extends JpaRepository<ContentGenre, ContentGenreId> {
    
    default ContentGenre create(ContentGenre contentGenre) {
        return save(contentGenre);
    }
}
