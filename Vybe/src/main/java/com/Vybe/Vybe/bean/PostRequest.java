package com.Vybe.Vybe.bean;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter

public class PostRequest {
	
	 @NotBlank(message = "Content is required")
	    private String content;

	    private String imageUrl; 

}
