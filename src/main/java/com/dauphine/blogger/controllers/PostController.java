package com.dauphine.blogger.controllers;

import com.dauphine.blogger.models.Post;
import com.dauphine.blogger.services.PostService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/v1/posts")
@Tag(name = "Post")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping
    @Operation(summary = "Get all posts")
    public ResponseEntity<List<Post>> getAll(
            @RequestParam(required = false) String value,
            @RequestParam(required = false) UUID categoryId) {
        return ResponseEntity.ok(postService.getAll(value, categoryId));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get post by id")
    public ResponseEntity<Post> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(postService.getById(id));
    }

    @PostMapping
    @Operation(summary = "Create a post")
    public ResponseEntity<Post> create(@RequestBody Map<String, String> body) {
        Post created = postService.create(
                body.get("title"),
                body.get("content"),
                UUID.fromString(body.get("categoryId"))
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a post")
    public ResponseEntity<Post> update(@PathVariable UUID id, @RequestBody Map<String, String> body) {
        Post updated = postService.update(
                id,
                body.get("title"),
                body.get("content"),
                UUID.fromString(body.get("categoryId"))
        );
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a post")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        postService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
