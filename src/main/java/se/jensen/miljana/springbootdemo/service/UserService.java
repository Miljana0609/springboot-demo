package se.jensen.miljana.springbootdemo.service;


import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import se.jensen.miljana.springbootdemo.dto.PostResponseDTO;
import se.jensen.miljana.springbootdemo.dto.UserRequestDTO;
import se.jensen.miljana.springbootdemo.dto.UserResponseDTO;
import se.jensen.miljana.springbootdemo.dto.UserWithPostsResponseDto;
import se.jensen.miljana.springbootdemo.mapper.UserMapper;
import se.jensen.miljana.springbootdemo.model.User;
import se.jensen.miljana.springbootdemo.repository.UserRepository;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, UserMapper userMapper, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
    }

    // === GET ALL ===
    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(UserMapper::toDto)
                .toList();
    }

    // === GET BY ID ===
    public UserResponseDTO getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Ingen USER hittades med id: " + id));
        return UserMapper.toDto(user);
    }

    // === GET BY USERNAME ===
    public UserResponseDTO getUserByUsername(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new NoSuchElementException("Ingen USER hittades med Username: " + username));
        return UserMapper.toDto(user);
    }

    // === ADD USER ===
    public UserResponseDTO addUser(UserRequestDTO userDto) {
        User user = UserMapper.fromDto(userDto);
        user.setPassword(passwordEncoder.encode(user.getPassword()));

//        String hashedPassword = passwordEncoder.encode(userDto.password());
//        user.setPassword(hashedPassword);

        boolean exists = userRepository.existsByUsernameOrEmail(user.getUsername(), user.getEmail());
        if (exists) {
            throw new IllegalArgumentException("User med detta username eller email finns redan i databasen!");
        }
        User savedUser = userRepository.save(user);
        return UserMapper.toDto(savedUser);
    }

    // === UPDATE ===
    public UserResponseDTO updateUser(Long id, UserRequestDTO dto) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("User hittades ej"));

        user.setUsername(dto.username());
        user.setPassword(passwordEncoder.encode(dto.password()));
        user.setProfileImagePath(dto.profileImagePath());
        user.setBio(dto.bio());
        user.setEmail(dto.email());
        user.setRole(dto.role());
        user.setDisplayName(dto.displayName());

        User saved = userRepository.save(user);
        return UserMapper.toDto(saved);
    }

    // === DELETE ===
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new NoSuchElementException("User hittades ej");
        }
        userRepository.deleteById(id);
    }


    // === GET USER WITH POSTS ===
    public UserWithPostsResponseDto getUserWithPosts(Long id) {
        User user = userRepository.findUserWithPosts(id)
                .orElseThrow(() -> new NoSuchElementException("Kunde inte hitta user med id: " + id));

        //Konvertera Posts -> DTO
        List<PostResponseDTO> posts = user.getPosts().stream()
                .map(p -> new PostResponseDTO(
                        p.getId(),
                        p.getText(),
                        p.getCreatedAt()
                )).toList();

        //Konvertera User -> DTO
        UserResponseDTO userDto = new UserResponseDTO(
                user.getId(),
                user.getUsername(),
                user.getRole(),
//                user.getPassword(),
                user.getEmail(),
                user.getBio(),
                user.getProfileImagePath(),
                user.getDisplayName()
        );
        //Slå ihop User + Posts
        return new UserWithPostsResponseDto(userDto, posts);
    }

}
