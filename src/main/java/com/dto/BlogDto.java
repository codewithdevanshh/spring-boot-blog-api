package com.dto;  // Defines the package for this Data Transfer Object (DTO)

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 *   Blog Data Transfer Object (DTO)
 * - This class is used to transfer blog data between the client and the server.
 * - It ensures that only the required fields are exposed instead of the full entity.
 */
public class BlogDto {
    
    private Long blogId;  // Unique identifier for the blog

    @NotBlank  // Ensures the blog title is not empty
    @Size(min = 3, max = 100)  // Restricts title length between 3 and 100 characters
    private String blogTitle;

    @NotBlank  // Ensures the blog content is not empty
    @Size(min = 3, max = 200)  // Restricts content length between 3 and 200 characters
    private String blogContent;

    /**
     *   Default Constructor
     * - Required for object mapping and serialization.
     */
    public BlogDto() {}

    /**
     *   Parameterized Constructor
     * - Used when creating or retrieving blog data.
     */
    public BlogDto(Long blogId, String blogTitle, String blogContent) {
        this.blogId = blogId;
        this.blogTitle = blogTitle;
        this.blogContent = blogContent;
    }

    //   Getters & Setters (Used to access and modify private fields)

    public Long getBlogId() { return blogId; }
    public void setBlogId(Long blogId) { this.blogId = blogId; }

    public String getBlogTitle() { return blogTitle; }
    public void setBlogTitle(String blogTitle) { this.blogTitle = blogTitle; }

    public String getBlogContent() { return blogContent; }
    public void setBlogContent(String blogContent) { this.blogContent = blogContent; }
}
