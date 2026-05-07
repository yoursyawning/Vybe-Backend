package com.Vybe.Vybe.Service;

import java.util.List;
import com.Vybe.Vybe.bean.PostResponse;

public interface AdminService {
    List<PostResponse> getPendingPosts();
    PostResponse approvePost(Long postId);
    void deletePost(Long postId);
}