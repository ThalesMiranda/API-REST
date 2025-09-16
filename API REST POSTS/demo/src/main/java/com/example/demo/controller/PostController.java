package com.example.demo.controller;

import com.example.demo.model.Post;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/posts")
public class PostController {

    // Simulação de um banco
    private List<Post> posts = new ArrayList<>();
    private long nextId = 1;

    public PostController() {
        Post post1 = new Post();
        post1.setId(nextId++);
        post1.setTitulo("Meu post 1");
        post1.setConteudo("Conteudo do post 1");
        post1.setDataCriacao("21/02/2025");
        posts.add(post1);

        Post post2 = new Post();
        post2.setId(nextId++);
        post2.setTitulo("Meu post 2");
        post2.setConteudo("Conteudo do post 2");
        post2.setDataCriacao("22/02/2025");
        posts.add(post2);
    }
    
    // GET /posts - Apresenta todos os posts
    @GetMapping
    public List<Post> getAllPosts() {
        return posts;
    }

    // POST /posts - Cadastra um novo post
    @PostMapping
    public ResponseEntity<Post> createPost(@RequestBody Post newPost) {
        newPost.setId(nextId++);
        posts.add(newPost);
        return new ResponseEntity<>(newPost, HttpStatus.CREATED);
    }

    // GET /posts/{id} - Detalhes de um post específico
    @GetMapping("/{id}")
    public ResponseEntity<Post> getPostById(@PathVariable long id) {
        Optional<Post> foundPost = posts.stream()
                .filter(post -> post.getId() == id)
                .findFirst();

        if (foundPost.isPresent()) {
            return new ResponseEntity<>(foundPost.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // PUT /posts/{id} - Atualização de um post específico
    @PutMapping("/{id}")
    public ResponseEntity<Post> updatePost(@PathVariable long id, @RequestBody Post updatedPost) {
        Optional<Post> foundPost = posts.stream()
                .filter(post -> post.getId() == id)
                .findFirst();

        if (foundPost.isPresent()) {
            Post postToUpdate = foundPost.get();
            postToUpdate.setTitulo(updatedPost.getTitulo());
            postToUpdate.setConteudo(updatedPost.getConteudo());
            postToUpdate.setDataCriacao(updatedPost.getDataCriacao());
            return new ResponseEntity<>(postToUpdate, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    // DELETE /posts/{id} - Deleta post específico
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePost(@PathVariable long id) {
        boolean removed = posts.removeIf(post -> post.getId() == id);
        
        if (removed) {
            return new ResponseEntity<>(HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}