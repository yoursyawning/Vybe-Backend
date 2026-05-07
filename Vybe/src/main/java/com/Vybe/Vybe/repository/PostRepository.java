package com.Vybe.Vybe.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Vybe.Vybe.entity.Post;
import com.Vybe.Vybe.entity.User;

public interface PostRepository extends JpaRepository<Post, Long> {
	
	List<Post> findByCreatedBy(User user);
	
	 List<Post> findByApprovedTrueAndCreatedByNot(User user);
	 
	 List<Post> findByApprovedFalse();
	 
	 List<Post> findAllByOrderByCreatedAtDesc();

	  

}
