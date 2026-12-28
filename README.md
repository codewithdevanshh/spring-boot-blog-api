# Spring Boot Blog API

A Spring Boot REST service for writing blog posts and attaching comments to them. Start with a post, use its generated ID to add a comment, then retrieve the conversation for that post.

**Java 21 · Spring Boot 3.3 · Spring Data JPA · MySQL · Maven**

## Request lifecycle

```mermaid
flowchart TD
  A["HTTP request"] --> B["Controller and DTO validation"]
  B --> C["Blog or comment service"]
  C --> D["JPA repository"]
  D --> E["MySQL"]
  C -->|Missing resource| F["Exception handler"]
```

The [blog controller](src/main/java/com/controller/BlogController.java) handles individual posts. The [comment controller](src/main/java/com/controller/CommentController.java) accepts a blog ID to associate a comment with its post. The examples below use both resources in order.

## Run locally

1. Install JDK 21 and Maven. Create a local MySQL database named `blog_db` and give a development user access to it.
2. Set `SPRING_DATASOURCE_USERNAME` and `SPRING_DATASOURCE_PASSWORD` in your shell. Override `SPRING_DATASOURCE_URL` if MySQL runs elsewhere. Use a disposable database because Hibernate updates the schema at startup.
3. From the repository root, run `mvn spring-boot:run`. Open [Swagger UI](http://localhost:8080/swagger-ui/index.html) to explore the endpoints.

## Try the API

```bash
curl -i http://localhost:8080/api/blogs \
  -H 'Content-Type: application/json' \
  -d '{"blogTitle":"Release notes","blogContent":"The comments API is ready for review."}'
```

Expect **201 Created**. Replace `1` below with the returned `blogId`.

```bash
curl http://localhost:8080/api/comments \
  -H 'Content-Type: application/json' \
  -d '{"blogId":1,"comment":"Which endpoints changed?"}'
curl http://localhost:8080/api/comments/1/comments
```

| Action | Method and path |
| --- | --- |
| Create a post | `POST /api/blogs` |
| Read, replace or delete one post | `GET`, `PUT`, `DELETE /api/blogs/{id}` |
| Add a comment | `POST /api/comments` |
| Read comments for one post | `GET /api/comments/{blogid}/comments` |

## Follow a request

[BlogController](src/main/java/com/controller/BlogController.java) validates the [request DTO](src/main/java/com/dto/BlogDto.java). [BlogServiceImpl](src/main/java/com/service/BlogServiceImpl.java) maps between DTOs and entities and calls the JPA repository. [GlobalExceptionHandler](src/main/java/com/exception/GlobalExceptionHandler.java) handles application errors.

Try a two-character title to see validation in action. Titles require 3–100 characters and content requires 3–200. The API has no sign-in layer, so keep the demo local.
