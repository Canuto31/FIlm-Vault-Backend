package com.filmvault.miapi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.filmvault.miapi.models.Episode;

public interface EpisodeRepository extends JpaRepository<Episode, Long> {
    
    default Episode create(Episode episode) {
        return save(episode);
    }
}
