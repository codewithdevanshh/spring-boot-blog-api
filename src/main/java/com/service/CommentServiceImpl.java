package com.service;  // Defines the package for this service implementation

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import com.dto.CommentDto;
import com.entity.BlogEntity;
import com.entity.CommentEntity;
import com.exception.BlogNotFoundException;
import com.repository.BlogRepository;
import com.repository.CommentRepository;

/**
 *  Implementation of `CommentService` interface
 * - Handles business logic for comment-related operations.
 * - Uses `CommentRepository` and `BlogRepository` for database interactions.
 */
@Service  // Marks this class as a Spring Service Component
public class CommentServiceImpl implements CommentService {

    private CommentRepository commentRepository;
    private BlogRepository blogRepository;

    /**
     *  Constructor-based Dependency Injection
     * - Injects `CommentRepository` and `BlogRepository` dependencies.
     */
    public CommentServiceImpl(CommentRepository commentRepository, BlogRepository blogRepository) {
        this.commentRepository = commentRepository;
        this.blogRepository = blogRepository;
    }

    /**
     *  Post a comment on a blog
     * - Finds the blog by ID (throws exception if not found).
     * - Saves the comment in the database.
     * - Returns the created CommentDto.
     * @param commentDto Comment data from the request
     * @return The saved CommentDto with a generated comment ID
     */
    @Override
    public CommentDto postComment(CommentDto commentDto) {
        // Fetch the blog by ID or throw an exception if it doesn't exist
        BlogEntity blog = blogRepository.findById(commentDto.getBlogId())
                .orElseThrow(() -> new BlogNotFoundException("Blog not found with ID: " + commentDto.getBlogId()));

        // Convert DTO to Entity and save it
        CommentEntity comment = new CommentEntity(commentDto.getComment(), blog);
        commentRepository.save(comment);

        // Set the generated ID in DTO and return
        commentDto.setCommentId(comment.getCommentId());
        return commentDto;
    }

    /**
     *  Retrieve all comments for a specific blog
     * - Finds the blog by ID (throws exception if not found).
     * - Extracts comments and returns them as a list of Strings.
     * @param id Blog ID for which comments are fetched
     * @return List of comment texts associated with the blog
     */
    @Override
    public List<String> getCommentsOf(Long id) {
        // Fetch the blog by ID or throw an exception if it doesn't exist
        BlogEntity blog = blogRepository.findById(id)
                .orElseThrow(() -> new BlogNotFoundException("Blog not found with ID: " + id));

        // Extract comments from blog entity and return as a list of Strings
        List<String> commentsList = new ArrayList<>();
        for (CommentEntity comment : blog.getCommentsList()) {
            commentsList.add(comment.getComment());
        }
        return commentsList;
    }
}
