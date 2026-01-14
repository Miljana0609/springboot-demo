package se.jensen.miljana.springbootdemo.dto;

import java.time.LocalDateTime;

public record PostResponseDTO(Long id, String text, LocalDateTime createdAt) {

    public PostResponseDTO(Long id, String text, LocalDateTime createdAt) {
        this.id = id;
        this.text = text;
        this.createdAt = createdAt;
    }
}
