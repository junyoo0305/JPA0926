package com.du.jpa0926;

import com.du.jpa0926.entity.Post;
import com.du.jpa0926.repository.PostRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Optional;

@SpringBootTest
class Jpa0926ApplicationTests {
    @Autowired
    private PostRepository postRepository;

    @Test
    void insertPost() {
        Post post = Post.builder()
                .title("으엥에에에")
                .content("안녕하세요")
                .author("똥이")
                .build();
        postRepository.save(post);
    }

    @Test
    void findPostById() {
        Optional<Post> post = postRepository.findById(1L); // select는 성공
        System.out.println(post);
    }

    @Test
    void findAllPosts() {
        List<Post> posts = postRepository.findAll();
        for (Post post : posts) {
            System.out.println(post);
        }
    }

    @Test
    void updatePost() {
        Post post = postRepository.findById(1L).get();
        post.setAuthor("수정됨");
        post.setTitle("수정제목");
        postRepository.save(post);

    }

    @Test
    void deletePost() {
        postRepository.deleteById(1L);
    }
}
