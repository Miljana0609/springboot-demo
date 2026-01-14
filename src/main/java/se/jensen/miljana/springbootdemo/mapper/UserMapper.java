package se.jensen.miljana.springbootdemo.mapper;

import org.springframework.stereotype.Component;
import se.jensen.miljana.springbootdemo.dto.UserRequestDTO;
import se.jensen.miljana.springbootdemo.dto.UserResponseDTO;
import se.jensen.miljana.springbootdemo.model.User;

@Component
public class UserMapper {

    public static User fromDto(UserRequestDTO dto) {
        User user = new User();
        setUserValues(user, dto);
        return user;
    }

    public static UserResponseDTO toDto(User user) {
        return new UserResponseDTO(
                user.getId(),
                user.getUsername(),
                user.getRole(),
//                user.getPassword(),
                user.getEmail(),
                user.getBio(),
                user.getProfileImagePath(),
                user.getDisplayName());
    }

    private static void setUserValues(User user, UserRequestDTO dto) {
        user.setProfileImagePath(dto.profileImagePath());
        user.setRole(dto.role());
        user.setPassword(dto.password());
        user.setEmail(dto.email());
        user.setBio(dto.bio());
        user.setUsername(dto.username());
        user.setDisplayName(dto.displayName());
    }
}
