package com.Vybe.Vybe.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Vybe.Vybe.Service.AdminService;
import com.Vybe.Vybe.bean.PostResponse;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    // Get all pending posts
    @GetMapping("/posts/pending")
    public ResponseEntity<List<PostResponse>> getPendingPosts() {
        return ResponseEntity.ok(adminService.getPendingPosts());
    }

    // Approve a post
    @PutMapping("/posts/{postId}/approve")
    public ResponseEntity<PostResponse> approvePost(@PathVariable Long postId) {
        return ResponseEntity.ok(adminService.approvePost(postId));
    }

    // Admin delete any post
    @DeleteMapping("/posts/{postId}")
    public ResponseEntity<String> deletePost(@PathVariable Long postId) {
        adminService.deletePost(postId);
        return ResponseEntity.ok("Post deleted by admin");
    }
}