package se.jensen.miljana.springbootdemo.dto;

import java.util.List;

public record UserWithPostsResponseDto(
        UserResponseDTO user,
        List<PostResponseDTO> posts) {
}
