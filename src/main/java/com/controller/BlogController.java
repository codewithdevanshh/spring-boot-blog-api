package com.controller;  // Defines the package for the blog controller

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.dto.BlogDto;
import com.service.BlogService;
import jakarta.validation.Valid;

/**
 *   This is the Blog Controller.
 * - It handles all blog-related API requests.
 * - Uses `@RestController` to make it a REST API.
 */
@RestController
@RequestMapping("/api/blogs")  // All routes here will be prefixed with /api/blogs
public class BlogController {

    private BlogService blogService;

    // Dependency Injection via constructor
    public BlogController(BlogService blogService) {
        this.blogService = blogService;
    }

    /**
     *   Create a new blog
     * - Takes blog details in the request body.
     * - Returns the saved blog along with HTTP 201 (Created) status.
     */
    @PostMapping
    public ResponseEntity<BlogDto> createBlog(@Valid @RequestBody BlogDto blogDto) {
        return new ResponseEntity<>(blogService.createBlog(blogDto), HttpStatus.CREATED);
    }

    /**
     *   Get a blog by its ID
     * - Fetches and returns the blog if it exists.
     * - Throws an error if the blog is not found.
     */
    @GetMapping("/{id}")
    public ResponseEntity<BlogDto> getBlogById(@PathVariable Long id) {
        return ResponseEntity.ok(blogService.getBlogById(id));
    }

    /**
     *   Update an existing blog
     * - Finds the blog, updates the details, and saves it.
     */
    @PutMapping("/{id}")
    public ResponseEntity<BlogDto> updateBlog(@PathVariable Long id, @Valid @RequestBody BlogDto blogDto) {
        return ResponseEntity.ok(blogService.updateBlog(id, blogDto));
    }

    /**
     *   Delete a blog
     * - Removes the blog from the database if it exists.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteBlog(@PathVariable Long id) {
        return ResponseEntity.ok(blogService.deleteBlog(id));
    }
}
