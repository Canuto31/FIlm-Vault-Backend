package com.filmvault.miapi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.filmvault.miapi.models.ContentPlatform;
import com.filmvault.miapi.models.ContentPlatformId;

public interface ContentPlatformRepository extends JpaRepository<ContentPlatform, ContentPlatformId> {
    
    default ContentPlatform create(ContentPlatform contentPlatform) {
        return save(contentPlatform);
    }
}
