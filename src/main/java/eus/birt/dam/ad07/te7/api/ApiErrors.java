package eus.birt.dam.ad07.te7.api;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import eus.birt.dam.ad07.te7.service.NotFoundException;
import eus.birt.dam.ad07.te7.service.InvalidCuadernoException;

@RestControllerAdvice
public class ApiErrors {

	@ExceptionHandler(NotFoundException.class)
	public ProblemDetail notFound(NotFoundException e) {
		return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
	}

	@ExceptionHandler(InvalidCuadernoException.class)
	public ProblemDetail invalidCuaderno(InvalidCuadernoException e) {
		return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, e.getMessage());
	}
}
