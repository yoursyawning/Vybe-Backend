package com.Vybe.Vybe.serviceimpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.Vybe.Vybe.Service.AdminService;
import com.Vybe.Vybe.bean.PostResponse;
import com.Vybe.Vybe.entity.Post;
import com.Vybe.Vybe.repository.PostRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final PostRepository postRepository;

    @Override
    public List<PostResponse> getPendingPosts() {
        return postRepository.findByApprovedFalse()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public PostResponse approvePost(Long postId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));
        post.setApproved(true);
        return mapToResponse(postRepository.save(post));
    }

    @Override
    public void deletePost(Long postId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));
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