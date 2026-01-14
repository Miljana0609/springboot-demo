package se.jensen.miljana.springbootdemo.service;


import org.springframework.stereotype.Service;
import se.jensen.miljana.springbootdemo.dto.PostRequestDTO;
import se.jensen.miljana.springbootdemo.dto.PostResponseDTO;
import se.jensen.miljana.springbootdemo.model.Post;
import se.jensen.miljana.springbootdemo.model.User;
import se.jensen.miljana.springbootdemo.repository.PostRepository;
import se.jensen.miljana.springbootdemo.repository.UserRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class PostService {
    private UserRepository userRepository;
    private PostRepository postRepository;


    public PostService(UserRepository userRepository, PostRepository postRepository) {
        this.userRepository = userRepository;
        this.postRepository = postRepository;
    }

    // === CREATE POST ===
    public PostResponseDTO createPost(Long userId, PostRequestDTO postDto) {
        Post post = new Post();
        post.setText(postDto.text());
        post.setCreatedAt(LocalDateTime.now());

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NoSuchElementException("Kunde inte hitta user med id: " + userId));
        post.setUser(user);
        Post savedPost = postRepository.save(post);

        return new PostResponseDTO(savedPost.getId(), savedPost.getText(), savedPost.getCreatedAt());
    }

    // === GET ALL POSTS ===
    public List<PostResponseDTO> getAllPosts() {
        return postRepository.findAll()
                .stream()
                .map(post -> new PostResponseDTO(
                        post.getId(), post.getText(), post.getCreatedAt()
                )).toList();
    }

    // === GET POST BY ID ===
    public PostResponseDTO getPostById(Long id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException(
                        "Kunde inte hitta post med id: " + id));

        return new PostResponseDTO(post.getId(), post.getText(), post.getCreatedAt());
    }

    // === UPDATE POST ===
    public PostResponseDTO updatePost(Long id, PostRequestDTO dto) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Kunde inte hitta post med id: " + id));

        post.setText(dto.text());

        Post updated = postRepository.save(post);

        return new PostResponseDTO(
                updated.getId(), updated.getText(), updated.getCreatedAt());
    }

    // === DELETE POST ===
    public void deletePost(Long id) {
        if (!postRepository.existsById(id)) {
            throw new NoSuchElementException("Kunde inte hitta post med id: " + id);
        }
        postRepository.deleteById(id);
    }

}
