package com.service;  // Defines the package for this service implementation

import org.springframework.stereotype.Service;
import com.dto.BlogDto;
import com.entity.BlogEntity;
import com.exception.BlogNotFoundException;
import com.repository.BlogRepository;

/**
 *  Implementation of the `BlogService` interface
 * - Handles the business logic for blog operations.
 * - Uses `BlogRepository` to interact with the database.
 */
@Service  // Marks this class as a Spring Service Component
public class BlogServiceImpl implements BlogService {

    private BlogRepository blogRepository;

    /**
     *  Constructor-based Dependency Injection
     * - Injects the `BlogRepository` to interact with the database.
     */
    public BlogServiceImpl(BlogRepository blogRepository) {
        this.blogRepository = blogRepository;
    }

    /**
     *  Create a new blog
     * - Converts DTO to Entity, saves it in the database, and returns the saved blog as a DTO.
     * @param blogDto Blog data from the request
     * @return The created BlogDto with a generated blog ID
     */
    @Override
    public BlogDto createBlog(BlogDto blogDto) {
        BlogEntity blog = new BlogEntity(blogDto.getBlogTitle(), blogDto.getBlogContent());
        blog = blogRepository.save(blog);  // Save to the database
        return new BlogDto(blog.getBlogId(), blog.getBlogTitle(), blog.getBlogContent());
    }

    /**
     *  Retrieve a blog by its ID
     * - Fetches the blog from the database if it exists.
     * - Throws `BlogNotFoundException` if the blog does not exist.
     * @param id Blog ID
     * @return BlogDto containing blog details
     */
    @Override
    public BlogDto getBlogById(Long id) {
        BlogEntity blog = blogRepository.findById(id)
                .orElseThrow(() -> new BlogNotFoundException("Blog not found with ID: " + id));
        return new BlogDto(blog.getBlogId(), blog.getBlogTitle(), blog.getBlogContent());
    }

    /**
     *  Update an existing blog
     * - Finds the blog by ID, updates its details, and saves it again.
     * - Throws `BlogNotFoundException` if the blog does not exist.
     * @param id Blog ID to be updated
     * @param blogDto Updated blog data
     * @return The updated BlogDto
     */
    @Override
    public BlogDto updateBlog(Long id, BlogDto blogDto) {
        BlogEntity blog = blogRepository.findById(id)
                .orElseThrow(() -> new BlogNotFoundException("Blog not found with ID: " + id));
        blog.setBlogTitle(blogDto.getBlogTitle());
        blog.setBlogContent(blogDto.getBlogContent());
        blogRepository.save(blog);  // Save updated blog
        return blogDto;
    }

    /**
     *  Delete a blog by its ID
     * - Throws `BlogNotFoundException` if the blog does not exist.
     * - Deletes the blog from the database.
     * @param id Blog ID to delete
     * @return `true` if deletion was successful
     */
    @Override
    public boolean deleteBlog(Long id) {
        BlogEntity blog = blogRepository.findById(id)
                .orElseThrow(() -> new BlogNotFoundException("Blog not found with ID: " + id));
        blogRepository.delete(blog);  // Deletes the blog
        return true;
    }
}
