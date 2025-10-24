package com.team_2.social_media_api.controllers.advice;

import com.team_2.social_media_api.dtos.ErrorDto;
import com.team_2.social_media_api.exceptions.BadRequestException;
import com.team_2.social_media_api.exceptions.NotAuthorizedException;
import com.team_2.social_media_api.exceptions.NotFoundException;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.beans.TypeMismatchException;
import org.springframework.core.convert.ConversionFailedException;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@ControllerAdvice(basePackages = {"com.team_2.social_media_api.controllers"})
@ResponseBody
public class GlobalExceptionHandler {

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(BadRequestException.class)
    public ErrorDto handleBadRequest(HttpServletRequest request, BadRequestException ex) {
        return new ErrorDto(ex.getMessage());
    }

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(NotFoundException.class)
    public ErrorDto handleNotFound(HttpServletRequest request, NotFoundException ex) {
        return new ErrorDto(ex.getMessage());
    }

    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    @ExceptionHandler(NotAuthorizedException.class)
    public ErrorDto handleUnauthorized(HttpServletRequest request, NotAuthorizedException ex) {
        return new ErrorDto(ex.getMessage());
    }

    // Map common framework binding/conversion and body parse issues to 400
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler({
            MethodArgumentTypeMismatchException.class,
            TypeMismatchException.class,
            ConversionFailedException.class,
            NumberFormatException.class
    })
    public ErrorDto handleTypeMismatch(HttpServletRequest request, Exception ex) {
        return new ErrorDto("Invalid request parameter: " + ex.getMessage());
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ErrorDto handleUnreadableBody(HttpServletRequest request, HttpMessageNotReadableException ex) {
        return new ErrorDto("Malformed request body: " + ex.getMostSpecificCause().getMessage());
    }
}
