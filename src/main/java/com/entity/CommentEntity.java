package com.entity;  // Defines the package for this entity class

import jakarta.persistence.*;

/**
 *  Comment Entity (Database Representation of a Comment)
 * - This class maps to the 'comments' table in the database.
 * - Each comment is linked to a specific blog.
 */
@Entity
@Table(name = "comments")  // Specifies the table name in the database
public class CommentEntity {

    @Id  // Marks this field as the Primary Key
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // Auto-incrementing primary key
    private Long commentId;

    /**
     *  Many-to-One Relationship with BlogEntity
     * - Each comment belongs to a single blog.
     * - `@JoinColumn(name = "blogId")`: This creates a foreign key column 'blogId' in the comments table.
     * - `nullable = false`: A comment **must** be linked to a blog.
     */
    @ManyToOne
    @JoinColumn(name = "blogId", nullable = false)
    private BlogEntity blogEntity;

    @Column(nullable = false)  // Ensures the comment text cannot be null
    private String comment;  // Stores the comment text

    /**
     *  Default Constructor
     * - Required by JPA.
     */
    public CommentEntity() {}

    /**
     * 🛠️ Parameterized Constructor
     * - Used when creating a new comment.
     */
    public CommentEntity(String comment, BlogEntity blogEntity) {
        this.comment = comment;
        this.blogEntity = blogEntity;
    }

    //  Getters & Setters (Encapsulation for private fields)

    public Long getCommentId() { return commentId; }
    public void setCommentId(Long commentId) { this.commentId = commentId; }

    public BlogEntity getBlogEntity() { return blogEntity; }
    public void setBlogEntity(BlogEntity blogEntity) { this.blogEntity = blogEntity; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }
}
