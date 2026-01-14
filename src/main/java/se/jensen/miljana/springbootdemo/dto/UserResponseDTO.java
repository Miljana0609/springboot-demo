package se.jensen.miljana.springbootdemo.dto;

public record UserResponseDTO(
        Long id,
        String username,
        String role,
//        String password,
        String email,
        String bio,
        String profileImagePath,
        String displayName
) {
}


