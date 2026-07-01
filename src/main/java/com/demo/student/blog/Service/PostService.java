package com.demo.student.blog.Service;

import com.demo.student.blog.Dto.Request.PostRequestDTO;
import com.demo.student.blog.Dto.Response.PostResponseDTO;
import org.springframework.stereotype.Service;

import java.util.List;

public interface PostService {
    PostResponseDTO createPost(PostRequestDTO postRequestDTO);
    List<PostResponseDTO> getAllPosts();
    PostResponseDTO getPostById(Long id);
    PostResponseDTO updatePost(Long id, PostRequestDTO dto);
    String deletePost(Long id);
}
