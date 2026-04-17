package com.filmvault.miapi.dto;

public record ContentGenreCreateRequest(
        Long contentId,
        Long genreId) {
}

