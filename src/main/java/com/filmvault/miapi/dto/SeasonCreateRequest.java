package com.filmvault.miapi.dto;

public record SeasonCreateRequest(
        Long contentId,
        Integer seasonNumber,
        Integer releaseYear) {
}

