package com.filmvault.miapi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.filmvault.miapi.models.EpisodeWatch;

public interface EpisodeWatchRepository extends JpaRepository<EpisodeWatch, Long> {
    
    default EpisodeWatch create(EpisodeWatch episodeWatch) {
        return save(episodeWatch);
    }
}
