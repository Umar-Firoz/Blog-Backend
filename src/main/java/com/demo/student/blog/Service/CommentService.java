package com.demo.student.blog.Service;

import com.demo.student.blog.Dto.Request.CommentRequestDTO;
import com.demo.student.blog.Dto.Response.CommentResponseDTO;
import com.demo.student.blog.Entity.Comments;

import java.util.List;

public interface CommentService {
    CommentResponseDTO createComment(Long id,CommentRequestDTO commentRequestDTO);
    List<CommentResponseDTO> getCommentsByPost(Long postId);
}
