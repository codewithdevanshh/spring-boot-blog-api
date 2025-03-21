package com.service;  // Defines the package for this service interface

import com.dto.BlogDto;
import java.util.List;

/**
 *   Blog Service Interface
 * - Defines the business logic for handling blogs.
 * - This is implemented by `BlogServiceImpl`.
 */
public interface BlogService {

    /**
     *  Create a new blog
     * - Takes blog details as input and saves them in the database.
     * @param blogDto Data Transfer Object containing blog details
     * @return The saved BlogDto with generated blog ID
     */
    BlogDto createBlog(BlogDto blogDto);

    /**
     *  Retrieve a blog by ID
     * - Fetches a blog from the database if it exists.
     * - Throws an exception if the blog is not found.
     * @param id Unique identifier of the blog
     * @return BlogDto containing blog details
     */
    BlogDto getBlogById(Long id);

    /**
     *  Update an existing blog
     * - Finds the blog by ID, updates the details, and saves it again.
     * @param id Blog ID to update
     * @param blogDto Updated blog data
     * @return Updated BlogDto object
     */
    BlogDto updateBlog(Long id, BlogDto blogDto);

    /**
     *  Delete a blog
     * - Removes a blog from the database if it exists.
     * - Throws an exception if the blog is not found.
     * @param id Blog ID to delete
     * @return `true` if deletion is successful, `false` otherwise
     */
    boolean deleteBlog(Long id);
}
