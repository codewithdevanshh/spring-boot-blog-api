package com.service;  // Defines the package for this service interface

import java.util.List;
import com.dto.CommentDto;

/**
 *  Comment Service Interface
 * - Defines the business logic for handling comments.
 * - This is implemented by `CommentServiceImpl`.
 */
public interface CommentService {

    /**
     *  Post a comment on a blog
     * - Saves a comment associated with a blog.
     * @param commentDto Data Transfer Object containing comment details
     * @return The created CommentDto with a generated comment ID
     */
    CommentDto postComment(CommentDto commentDto);

    /**
     *  Retrieve all comments for a specific blog
     * - Fetches all comments linked to a given blog ID.
     * - Returns only the comment text, not full objects.
     * @param id Blog ID for which comments are fetched
     * @return List of comments (as Strings) for the given blog
     */
    List<String> getCommentsOf(Long id);
}
