package com.Vybe.Vybe.Service;

import java.util.List;
import com.Vybe.Vybe.bean.PostRequest;
import com.Vybe.Vybe.bean.PostResponse;

public interface PostService {
    PostResponse createPost(PostRequest request, Long userId);
    List<PostResponse> getMyPosts(Long userId);
    List<PostResponse> getOtherPosts(Long userId);
    PostResponse updatePost(Long postId, PostRequest request, Long userId);
    void deletePost(Long postId, Long userId);
}