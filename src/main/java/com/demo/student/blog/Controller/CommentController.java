package com.demo.student.blog.Controller;

import com.demo.student.blog.Dto.Request.CommentRequestDTO;
import com.demo.student.blog.Dto.Response.CommentResponseDTO;
import com.demo.student.blog.Service.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @PostMapping("/posts/{postId}/comments")
    public ResponseEntity<CommentResponseDTO> createComment(
            @PathVariable Long postId,
            @Valid @RequestBody CommentRequestDTO dto
    ) {
        return ResponseEntity.ok(
                commentService.createComment(postId, dto)
        );
    }

    @GetMapping("/posts/{postId}/comments")
    public ResponseEntity<List<CommentResponseDTO>> getCommentsByPost(
            @PathVariable Long postId
    ) {
        return ResponseEntity.ok(
                commentService.getCommentsByPost(postId)
        );
    }
}