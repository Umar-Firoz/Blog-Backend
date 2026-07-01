package com.demo.student.blog.Service.Impl;

import com.demo.student.blog.Dto.Request.CommentRequestDTO;
import com.demo.student.blog.Dto.Response.CommentResponseDTO;
import com.demo.student.blog.Entity.Comments;
import com.demo.student.blog.Entity.Post;
import com.demo.student.blog.Entity.User;
import com.demo.student.blog.Repository.CommentsRepository;
import com.demo.student.blog.Repository.PostRepository;
import com.demo.student.blog.Repository.UserRepository;
import com.demo.student.blog.Service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {
    private final CommentsRepository commentsRepository;
    private final PostRepository postRepository;
    private final UserRepository userRepository;


    private User getCurrentUser() {
        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));
    }


    @Override
    public CommentResponseDTO createComment(Long id,CommentRequestDTO commentRequestDTO) {
        Comments comments=new Comments();
        Post post = postRepository.findById(id).orElseThrow(()->new RuntimeException("No Post exist with this id"));
        comments.setContent(commentRequestDTO.getContent());
        //comments.setCreatedAt(LocalDateTime.now());
        comments.setPost(post);
        comments.setUser(getCurrentUser());
        commentsRepository.save(comments);

        CommentResponseDTO responseDTO=new CommentResponseDTO();
        responseDTO.setCreatedAt(comments.getCreatedAt());
        responseDTO.setCommenterName(comments.getUser().getName());
        responseDTO.setContent(comments.getContent());
        responseDTO.setId(comments.getId());

        return responseDTO;
    }

    @Override
    public List<CommentResponseDTO> getCommentsByPost(Long postId) {

        postRepository.findById(postId)
                .orElseThrow(() ->
                        new RuntimeException("Post not found"));

        return commentsRepository.findByPostId(postId)
                .stream()
                .map(comment -> new CommentResponseDTO(
                        comment.getId(),
                        comment.getContent(),
                        comment.getUser().getName(),
                        comment.getCreatedAt()
                ))
                .toList();
    }
}
