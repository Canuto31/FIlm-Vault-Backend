package com.filmvault.miapi.controllers;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.filmvault.miapi.dto.ContentPlatformCreateRequest;
import com.filmvault.miapi.models.ContentPlatform;
import com.filmvault.miapi.services.ContentPlatformService;

@RestController
@RequestMapping("/api/content-platforms")
public class ContentPlatformController {

    private final ContentPlatformService contentPlatformService;

    public ContentPlatformController(ContentPlatformService contentPlatformService) {
        this.contentPlatformService = contentPlatformService;
    }

    @GetMapping
    public List<ContentPlatform> getAll() {
        return contentPlatformService.findAll();
    }

    @PostMapping
    public ResponseEntity<Map<String, Long>> create(@RequestBody ContentPlatformCreateRequest request) {
        ContentPlatform created = contentPlatformService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "contentId", created.getId().getContentId(),
                "platformId", created.getId().getPlatformId()));
    }

    @DeleteMapping("/{contentId}/{platformId}")
    public ResponseEntity<Void> delete(@PathVariable Long contentId, @PathVariable Long platformId) {
        contentPlatformService.delete(contentId, platformId);
        return ResponseEntity.noContent().build();
    }
}
