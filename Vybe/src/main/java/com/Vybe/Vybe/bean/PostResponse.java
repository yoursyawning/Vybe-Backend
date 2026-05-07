package com.Vybe.Vybe.bean;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class PostResponse {
	
	 private Long id;
	    private String content;
	    private String imageUrl;
	    private LocalDateTime createdAt;
	    private boolean approved;
	    private String createdByUsername;
	    private String createdByProfilePic;

}
