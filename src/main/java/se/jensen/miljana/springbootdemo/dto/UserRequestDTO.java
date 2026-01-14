package se.jensen.miljana.springbootdemo.dto;

import jakarta.validation.constraints.NotBlank;

public record UserRequestDTO(
        @NotBlank(message = "Användarnamn får inte vara tom.")
        String username,

        @NotBlank(message = "Lösenord får inte vara tom.")
        String password,

        @NotBlank(message = "Roll får inte vara tom.")
        String role,

        @NotBlank
        String email,

        @NotBlank
        String bio,

        @NotBlank
        String profileImagePath,

        @NotBlank
        String displayName
) {
}
