package com.controller;  // Defines the package for the comment controller

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.dto.CommentDto;
import com.service.CommentService;

/**
 * 📌 Comment Controller
 * - This handles API requests related to comments.
 * - Uses `@RestController` to define REST endpoints.
 */
@RestController
@RequestMapping("/api/comments")  // All routes in this controller will start with /api/comments
public class CommentController {

    private CommentService commentService;

    /**
     *  Constructor for dependency injection
     * - Spring automatically injects the `CommentService` when creating this controller.
     */
    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    /**
     *  Post a comment on a blog
     * - Takes comment details in the request body.
     * - Saves the comment and returns it with HTTP 201 (Created) status.
     */
    @PostMapping
    public ResponseEntity<CommentDto> postComment(@jakarta.validation.Valid @RequestBody CommentDto commentDto) {
        return new ResponseEntity<>(commentService.postComment(commentDto), HttpStatus.CREATED);
    }

    /**
     *  Get all comments for a specific blog
     * - Fetches and returns all comments related to the given blog ID.
     * - Returns HTTP 200 (OK) along with the list of comments.
     */
    @GetMapping("/{blogid}/comments")
    public ResponseEntity<List<String>> showAllComments(@PathVariable Long blogid) {
        List<String> comments = commentService.getCommentsOf(blogid);
        return ResponseEntity.ok(comments);
    }
}
