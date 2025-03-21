package com.entity;  // Defines the package for this entity class

import java.util.List;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

/**
 *   Blog Entity (Database Representation of a Blog)
 * - This class maps to the 'blogs' table in the database.
 * - It contains fields that represent blog details.
 */
@Entity
@Table(name = "blogs")  // Specifies the table name in the database
public class BlogEntity {
    
    @Id  // Marks this field as the Primary Key
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // Auto-incrementing primary key
    private Long blogId;

    @NotNull  // Ensures the blog title cannot be null
    private String blogTitle;

    @NotNull  // Ensures the blog content cannot be null
    private String blogContent;

    /**
     * - One-to-Many Relationship with Comments
     * - A blog can have multiple comments.
     * - `CascadeType.ALL`: If a blog is deleted, its comments are also deleted.
     * - `FetchType.LAZY`: Comments are loaded only when needed (improves performance).
     * - `mappedBy = "blogEntity"`: Specifies that BlogEntity is referenced in CommentEntity.
     */
    @OneToMany(mappedBy = "blogEntity", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<CommentEntity> commentsList;

    //  Getters & Setters (Encapsulation for private fields)

    public List<CommentEntity> getCommentsList() { return commentsList; }
    public void setCommentsList(List<CommentEntity> commentsList) { this.commentsList = commentsList; }

    /**
     *   Default Constructor
     * - Required by JPA.
     */
    public BlogEntity() {}

    /**
     *  Parameterized Constructor
     * - Used when creating a new blog.
     */
    public BlogEntity(String blogTitle, String blogContent) {
        this.blogTitle = blogTitle;
        this.blogContent = blogContent;
    }

    public Long getBlogId() { return blogId; }
    public void setBlogId(Long blogId) { this.blogId = blogId; }

    public String getBlogTitle() { return blogTitle; }
    public void setBlogTitle(String blogTitle) { this.blogTitle = blogTitle; }

    public String getBlogContent() { return blogContent; }
    public void setBlogContent(String blogContent) { this.blogContent = blogContent; }
}
