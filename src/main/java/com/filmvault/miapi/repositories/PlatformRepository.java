package com.filmvault.miapi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.filmvault.miapi.models.Platform;

public interface PlatformRepository extends JpaRepository<Platform, Long> {
    
    default Platform create(Platform platform) {
        return save(platform);
    }
}
