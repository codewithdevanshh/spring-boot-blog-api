package com.repository;  // Defines the package for this repository

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.entity.CommentEntity;

/**
 *  Repository Interface for CommentEntity
 * - Extends JpaRepository to provide built-in CRUD operations.
 * - No need to implement methods manually; Spring Data JPA handles them automatically.
 */
@Repository  // Marks this interface as a Spring Data Repository
public interface CommentRepository extends JpaRepository<CommentEntity, Long> {
    // JpaRepository provides basic CRUD methods like save(), findById(), deleteById(), etc.
}
