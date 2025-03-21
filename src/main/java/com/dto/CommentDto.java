package com.dto;  // Defines the package for this Data Transfer Object (DTO)

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 *   Comment Data Transfer Object (DTO)
 * - This class is used to transfer comment data between the client and server.
 * - It ensures that only relevant fields are exposed, improving security and maintainability.
 */
public class CommentDto {
    
    private Long commentId;  // Unique identifier for the comment

    @NotNull  // Ensures a comment is always associated with a blog
    private Long blogId;  // ID of the blog this comment belongs to

    @NotBlank  // Ensures the comment text is not empty
    @Size(min = 3, max = 200)  // Restricts comment length between 3 and 200 characters
    private String comment;  // The actual comment text

    //  Getters & Setters (Encapsulation: Used to access and modify private fields)

    public Long getCommentId() { return commentId; }
    public void setCommentId(Long commentId) { this.commentId = commentId; }

    public Long getBlogId() { return blogId; }
    public void setBlogId(Long blogId) { this.blogId = blogId; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }
}
