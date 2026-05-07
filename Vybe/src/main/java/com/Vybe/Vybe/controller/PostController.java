package com.Vybe.Vybe.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.Vybe.Vybe.Service.FileStorageService;
import com.Vybe.Vybe.Service.JwtUtil;
import com.Vybe.Vybe.Service.PostService;
import com.Vybe.Vybe.bean.PostRequest;
import com.Vybe.Vybe.bean.PostResponse;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;
    private final JwtUtil jwtUtil;
    private final FileStorageService fileStorageService; // ✅ add this

    // ✅ Updated - handles both text only and text + image
    @PostMapping(consumes = {"multipart/form-data", "application/json"})
    public ResponseEntity<PostResponse> createPost(
            @RequestParam("content") String content,
            @RequestParam(value = "image", required = false) MultipartFile image,
            HttpServletRequest httpRequest) {

        Long userId = jwtUtil.extractUserIdFromRequest(httpRequest);

        PostRequest request = new PostRequest();
        request.setContent(content);

        // ✅ save image if provided
        if (image != null && !image.isEmpty()) {
            String imageUrl = fileStorageService.saveFile(image);
            request.setImageUrl(imageUrl);
        }

        PostResponse response = postService.createPost(request, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/my")
    public ResponseEntity<List<PostResponse>> getMyPosts(HttpServletRequest httpRequest) {
        Long userId = jwtUtil.extractUserIdFromRequest(httpRequest);
        return ResponseEntity.ok(postService.getMyPosts(userId));
    }

    @GetMapping("/others")
    public ResponseEntity<List<PostResponse>> getOtherPosts(HttpServletRequest httpRequest) {
        Long userId = jwtUtil.extractUserIdFromRequest(httpRequest);
        return ResponseEntity.ok(postService.getOtherPosts(userId));
    }

    // ✅ Updated - handles image update too
    @PutMapping(value = "/{postId}", consumes = {"multipart/form-data", "application/json"})
    public ResponseEntity<PostResponse> updatePost(
            @PathVariable Long postId,
            @RequestParam("content") String content,
            @RequestParam(value = "image", required = false) MultipartFile image,
            HttpServletRequest httpRequest) {

        Long userId = jwtUtil.extractUserIdFromRequest(httpRequest);

        PostRequest request = new PostRequest();
        request.setContent(content);

        if (image != null && !image.isEmpty()) {
            String imageUrl = fileStorageService.saveFile(image);
            request.setImageUrl(imageUrl);
        }

        PostResponse response = postService.updatePost(postId, request, userId);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{postId}")
    public ResponseEntity<String> deletePost(
            @PathVariable Long postId,
            HttpServletRequest httpRequest) {
        Long userId = jwtUtil.extractUserIdFromRequest(httpRequest);
        postService.deletePost(postId, userId);
        return ResponseEntity.ok("Post deleted successfully");
    }
}