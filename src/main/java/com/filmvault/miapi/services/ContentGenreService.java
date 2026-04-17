package com.filmvault.miapi.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.filmvault.miapi.dto.ContentGenreCreateRequest;
import com.filmvault.miapi.models.ContentGenre;
import com.filmvault.miapi.models.Content;
import com.filmvault.miapi.models.Genre;
import com.filmvault.miapi.models.ContentGenreId;
import com.filmvault.miapi.repositories.ContentRepository;
import com.filmvault.miapi.repositories.ContentGenreRepository;
import com.filmvault.miapi.repositories.GenreRepository;

@Service
public class ContentGenreService {

    private final ContentGenreRepository contentGenreRepository;
    private final ContentRepository contentRepository;
    private final GenreRepository genreRepository;

    public ContentGenreService(ContentGenreRepository contentGenreRepository, ContentRepository contentRepository,
            GenreRepository genreRepository) {
        this.contentGenreRepository = contentGenreRepository;
        this.contentRepository = contentRepository;
        this.genreRepository = genreRepository;
    }

    public List<ContentGenre> findAll() {
        return contentGenreRepository.findAll();
    }

    public ContentGenre create(ContentGenreCreateRequest request) {
        Content content = contentRepository.findById(request.contentId())
                .orElseThrow(() -> new IllegalArgumentException("Content not found: " + request.contentId()));
        Genre genre = genreRepository.findById(request.genreId())
                .orElseThrow(() -> new IllegalArgumentException("Genre not found: " + request.genreId()));

        ContentGenre contentGenre = new ContentGenre(content, genre);
        return contentGenreRepository.create(contentGenre);
    }

    public void delete(Long contentId, Long genreId) {
        ContentGenreId id = new ContentGenreId(contentId, genreId);
        ContentGenre existing = contentGenreRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ContentGenre not found: " + contentId + " / " + genreId));
        contentGenreRepository.deleteById(existing.getId());
    }
}
