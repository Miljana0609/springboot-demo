package se.jensen.miljana.springbootdemo.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.jensen.miljana.springbootdemo.dto.PostRequestDTO;
import se.jensen.miljana.springbootdemo.dto.PostResponseDTO;
import se.jensen.miljana.springbootdemo.service.PostService;

import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }


    //READ - GET /posts
    @GetMapping
    public ResponseEntity<List<PostResponseDTO>> getAllPosts() {

        List<PostResponseDTO> posts = postService.getAllPosts();
        return ResponseEntity.ok(posts);
    }

    //READ - GET /posts/id
    @GetMapping("/{id}")
    public ResponseEntity<PostResponseDTO> getPostById(@PathVariable Long id) {

        PostResponseDTO post = postService.getPostById(id);
        return ResponseEntity.ok(post);
    }

    //UPDATE - PUT /post/id
    @PutMapping("/{id}")
    public ResponseEntity<PostResponseDTO> updatePost(@PathVariable Long id, @Valid @RequestBody PostRequestDTO dto) {

        PostResponseDTO updated = postService.updatePost(id, dto);
        return ResponseEntity.ok(updated);
    }

    //DELETE /post/id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePost(@PathVariable Long id) {
        postService.deletePost(id);
        return ResponseEntity.noContent().build();
    }
}
