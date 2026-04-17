package com.filmvault.miapi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.filmvault.miapi.models.Season;

public interface SeasonRepository extends JpaRepository<Season, Long> {
    
    default Season create(Season season) {
        return save(season);
    }
}
