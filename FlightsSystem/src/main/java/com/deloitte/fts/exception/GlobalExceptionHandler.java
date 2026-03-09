package com.deloitte.fts.exception;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.validation.BindException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

import java.util.NoSuchElementException;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NoSuchElementException.class)
    public ModelAndView handleNotFound(NoSuchElementException ex,
                                       HttpServletRequest request,
                                       HttpServletResponse response) {
        response.setStatus(HttpServletResponse.SC_NOT_FOUND);
        return buildErrorView(
                "Resource not found",
                messageOrDefault(ex.getMessage(), "The requested resource does not exist."),
                request
        );
    }

    @ExceptionHandler({IllegalArgumentException.class, BindException.class, MethodArgumentNotValidException.class})
    public ModelAndView handleBadRequest(Exception ex,
                                         HttpServletRequest request,
                                         HttpServletResponse response) {
        response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        return buildErrorView(
                "Invalid request",
                messageOrDefault(ex.getMessage(), "Please check your input and try again."),
                request
        );
    }

    @ExceptionHandler(Exception.class)
    public ModelAndView handleGeneric(Exception ex,
                                      HttpServletRequest request,
                                      HttpServletResponse response) {
        response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        return buildErrorView(
                "Something went wrong",
                "An unexpected error occurred. Please try again.",
                request
        );
    }

    private ModelAndView buildErrorView(String title, String message, HttpServletRequest request) {
        ModelAndView mav = new ModelAndView("error");
        mav.addObject("errorTitle", title);
        mav.addObject("errorMessage", message);
        mav.addObject("path", request.getRequestURI());
        return mav;
    }

    private String messageOrDefault(String message, String fallback) {
        return (message == null || message.trim().isEmpty()) ? fallback : message;
    }
}
