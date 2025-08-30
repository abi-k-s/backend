package com.newproject.aptiexbackend.exception;

import java.time.Instant;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
	public ProblemDetail handleResourceNotFound(ResourceNotFoundException ex) {
		ProblemDetail problem = ProblemDetail.forStatus(HttpStatus.NOT_FOUND);
		problem.setTitle("Resource Not Found");
		problem.setDetail(ex.getMessage());
		problem.setProperty("timestamp", Instant.now());
		problem.setProperty("errorCode", "NOT_FOUND_404");
		return problem;
	}

	@ExceptionHandler(IllegalArgumentException.class)
	public ProblemDetail handleIllegalArgument(IllegalArgumentException ex) {
		ProblemDetail problem = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
		problem.setTitle("Invalid Input");
		problem.setDetail(ex.getMessage());

		// Add custom fields
		problem.setProperty("timestamp", Instant.now());
		problem.setProperty("errorCode", "BAD_REQUEST_001");

		return problem;
	}

	@ExceptionHandler(RuntimeException.class)
	public ProblemDetail handleRuntime(RuntimeException ex) {
		ProblemDetail problem = ProblemDetail.forStatus(HttpStatus.INTERNAL_SERVER_ERROR);
		problem.setTitle("Server Error");
		problem.setDetail(ex.getMessage());

		// Add custom fields
		problem.setProperty("timestamp", Instant.now());
		problem.setProperty("errorCode", "SERVER_ERROR_500");

		return problem;
	}

	@ExceptionHandler(Exception.class)
	public ProblemDetail handleGeneric(Exception ex) {
		ProblemDetail problem = ProblemDetail.forStatus(HttpStatus.INTERNAL_SERVER_ERROR);
		problem.setTitle("Unexpected Error");
		problem.setDetail(ex.getMessage());

		problem.setProperty("timestamp", Instant.now());
		problem.setProperty("errorCode", "GENERIC_ERROR");

		return problem;
	}
}