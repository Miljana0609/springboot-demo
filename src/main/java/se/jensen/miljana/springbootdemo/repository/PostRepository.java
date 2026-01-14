package se.jensen.miljana.springbootdemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.jensen.miljana.springbootdemo.model.Post;

public interface PostRepository extends JpaRepository<Post, Long> {
}
