package icd3.commerce.beteacher.exception;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.web.bind.MethodArgumentNotValidException;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ErrorResponse {
	private String code;
	private String message;
	private List<ErrorField> errors;

	public static ErrorResponse of(String code, String message, MethodArgumentNotValidException ex) {
		List<ErrorField> errorFields = ex.getFieldErrors().stream()
			.map(fieldError -> new ErrorField(fieldError.getRejectedValue(), fieldError.getDefaultMessage()))
			.collect(Collectors.toList());
		return new ErrorResponse(code, message, errorFields);
	}

	@Getter
	@AllArgsConstructor
	public static class ErrorField {
		private Object value;
		private String message;
	}
}
