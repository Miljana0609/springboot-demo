package se.jensen.miljana.springbootdemo.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import se.jensen.miljana.springbootdemo.dto.*;
import se.jensen.miljana.springbootdemo.service.PostService;
import se.jensen.miljana.springbootdemo.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final PostService postService;
    private final UserService userService;

    public UserController(PostService postService, UserService userService) {
        this.postService = postService;
        this.userService = userService;
    }

    //READ - GET /users
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> getAllUsers() {
        List<UserResponseDTO> usersFromDb = userService.getAllUsers();
        return ResponseEntity.ok(usersFromDb);
    }

    //CREATE - POST
    @PostMapping
    public ResponseEntity<UserResponseDTO> createUser(@RequestBody UserRequestDTO dto) {
        UserResponseDTO created = userService.addUser(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // READ - GET /users/{id}
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }


    @PreAuthorize("hasRole('USER')")
    @GetMapping("/me")
    public ResponseEntity<UserResponseDTO> getMe(Authentication authentication) {
        String username = authentication.getName();
        UserResponseDTO dto = userService.getUserByUsername(username);
        return ResponseEntity.ok(dto);
    }

    //UPDATE - PUT /users/{id}
    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDTO> updateUser(@PathVariable Long id, @RequestBody UserRequestDTO dto) {
        UserResponseDTO updated = userService.updateUser(id, dto);
        return ResponseEntity.ok(updated);
    }

    //DELETE /users/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    //CREATE - POST /post/user
    @PostMapping("/{userId}/posts")
    public ResponseEntity<PostResponseDTO> createPostForUser(
            @PathVariable Long userId,
            @Valid @RequestBody PostRequestDTO requestDTO) {

        PostResponseDTO responseDTO = postService.createPost(userId, requestDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    //READ _ GET /user/posts
    @GetMapping("/{id}/with-posts")
    public ResponseEntity<UserWithPostsResponseDto> getUserWithPosts(@PathVariable Long id) {
        UserWithPostsResponseDto responseDto = userService.getUserWithPosts(id);

        return ResponseEntity.ok(responseDto);
    }


}
