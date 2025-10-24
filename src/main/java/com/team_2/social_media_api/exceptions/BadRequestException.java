package com.team_2.social_media_api.exceptions;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class BadRequestException extends RuntimeException {

	
	/**
	 * 
	 */
	private static final long serialVersionUID = -4275308343493239944L;
	private String message;
}
