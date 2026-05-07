package com.Vybe.Vybe.serviceimpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.Vybe.Vybe.repository.PostRepository;
import com.Vybe.Vybe.repository.UserRepository;
import com.Vybe.Vybe.Service.PostService;
import com.Vybe.Vybe.bean.PostRequest;
import com.Vybe.Vybe.bean.PostResponse;
import com.Vybe.Vybe.entity.Post;
import com.Vybe.Vybe.entity.User;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;

    @Override
    public PostResponse createPost(PostRequest request, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Post post = Post.builder()
                .content(request.getContent())
                .imageUrl(request.getImageUrl())
                .createdBy(user)
                .approved(false)
                .build();

        return mapToResponse(postRepository.save(post));
    }

    @Override
    public List<PostResponse> getMyPosts(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return postRepository.findByCreatedBy(user)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<PostResponse> getOtherPosts(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return postRepository.findByApprovedTrueAndCreatedByNot(user)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public PostResponse updatePost(Long postId, PostRequest request, Long userId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        if (!post.getCreatedBy().getId().equals(userId)) {
            throw new RuntimeException("You can only update your own posts");
        }

        post.setContent(request.getContent());
        post.setImageUrl(request.getImageUrl());
        post.setApproved(false); // reset approval after update

        return mapToResponse(postRepository.save(post));
    }

    @Override
    public void deletePost(Long postId, Long userId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        if (!post.getCreatedBy().getId().equals(userId)) {
            throw new RuntimeException("You can only delete your own posts");
        }

        postRepository.delete(post);
    }

    private PostResponse mapToResponse(Post post) {
        return PostResponse.builder()
                .id(post.getId())
                .content(post.getContent())
                .imageUrl(post.getImageUrl())
                .createdAt(post.getCreatedAt())
                .approved(post.isApproved())
                .createdByUsername(post.getCreatedBy().getUsername())
                .createdByProfilePic(post.getCreatedBy().getProfilePicture())
                .build();
    }
}