package com.team_2.social_media_api.exceptions;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class NotFoundException extends RuntimeException {
   
    /**
	 * 
	 */
	private static final long serialVersionUID = 3934895386860014447L;
	private String message;
}
