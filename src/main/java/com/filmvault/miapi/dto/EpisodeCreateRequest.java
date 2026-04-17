package com.filmvault.miapi.dto;

public record EpisodeCreateRequest(
        Long seasonId,
        Integer episodeNumber,
        String title,
        Integer durationMinutes) {
}

