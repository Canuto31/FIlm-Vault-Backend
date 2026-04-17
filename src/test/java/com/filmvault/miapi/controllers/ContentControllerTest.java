package com.filmvault.miapi.controllers;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.filmvault.miapi.dto.ContentCreateRequest;
import com.filmvault.miapi.models.Content;
import com.filmvault.miapi.services.ContentService;

@WebMvcTest(ContentController.class)
class ContentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private ContentService contentService;

    @Test
    void create_shouldReturnCreatedId() throws Exception {
        Content created = new Content();
        created.setId(1L);

        when(contentService.create(any(ContentCreateRequest.class))).thenReturn(created);

        LocalDateTime now = LocalDateTime.of(2026, 4, 16, 12, 0);
        ContentCreateRequest request = new ContentCreateRequest(
                "imdb",
                123L,
                "Test Title",
                "Test Description",
                2020,
                120,
                "MOVIE",
                "poster.jpg",
                10L,
                now,
                null);

        String json = objectMapper.writeValueAsString(request);

        mockMvc.perform(post("/api/contents")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L));
    }
}

