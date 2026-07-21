package icd3.commerce.beteacher.exception;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorResponse> validExceptionHandler(MethodArgumentNotValidException ex) {

		ErrorResponse response = ErrorResponse.of("Validation Failed", "입력값이 유효하지 않습니다.", ex);

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	}
}
