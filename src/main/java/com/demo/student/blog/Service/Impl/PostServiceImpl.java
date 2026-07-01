package com.demo.student.blog.Service.Impl;

import com.demo.student.blog.Dto.Request.PostRequestDTO;
import com.demo.student.blog.Dto.Response.PostResponseDTO;
import com.demo.student.blog.Entity.Post;
import com.demo.student.blog.Entity.User;
import com.demo.student.blog.Repository.PostRepository;
import com.demo.student.blog.Repository.UserRepository;
import com.demo.student.blog.Service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {
    private final PostRepository postRepository;
    private final UserRepository userRepository;


    //helper func this will get all the details of the logged-in user.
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
    public PostResponseDTO createPost(PostRequestDTO postRequestDTO) {
        Post post=new Post();
        User user=getCurrentUser();
        post.setTitle(postRequestDTO.getTitle());
        post.setBody(postRequestDTO.getBody());
        post.setCreatedAt(LocalDateTime.now());
        post.setUser(user);
        Post savedPost = postRepository.save(post);

        PostResponseDTO postResponseDTO=new PostResponseDTO();
        postResponseDTO.setTitle(savedPost.getTitle());
        postResponseDTO.setId(savedPost.getId());
        postResponseDTO.setBody(savedPost.getBody());
        postResponseDTO.setAuthorName(user.getName());
        postResponseDTO.setCreatedAt(savedPost.getCreatedAt());
        return postResponseDTO;
    }

    @Override
    public List<PostResponseDTO> getAllPosts() {
        return  postRepository.findAll()
                .stream()
                .map(post -> new PostResponseDTO(
                        post.getId(),
                        post.getTitle(),
                        post.getBody(),
                        post.getUser().getName(),
                        post.getCreatedAt()
                )).toList();
    }

    @Override
    public PostResponseDTO getPostById(Long id) {
        Post post=postRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("No post exist by this id"));
        return new PostResponseDTO(post.getId(),
                post.getTitle(),
                post.getBody(),
                post.getUser().getName(),
                post.getCreatedAt());
    }

    @Override
    public PostResponseDTO updatePost(Long id, PostRequestDTO dto) {
        User currentUser = getCurrentUser();
        Post post = postRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Post not found"));
        if (!post.getUser().getId().equals(currentUser.getId())) {
            throw new RuntimeException("Unauthorized");
        }
        post.setTitle(dto.getTitle());
        post.setBody(dto.getBody());
        Post updatedPost = postRepository.save(post);
        return new PostResponseDTO(
                updatedPost.getId(),
                updatedPost.getTitle(),
                updatedPost.getBody(),
                updatedPost.getUser().getName(),
                updatedPost.getCreatedAt()
        );
    }

    @Override
    public String deletePost(Long id) {
        User currentUser = getCurrentUser();
        Post post = postRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Post not found"));
        if (!post.getUser().getId().equals(currentUser.getId())) {
            throw new RuntimeException("Unauthorized");
        }
        postRepository.delete(post);
        return "Post deleted successfully";
    }

}
