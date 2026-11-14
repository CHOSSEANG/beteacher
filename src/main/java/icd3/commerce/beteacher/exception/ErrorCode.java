package icd3.commerce.beteacher.exception;

import org.springframework.http.HttpStatus;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {

	//Member 관련
	DUPLICATE_MEMBER("MEMBER_001", "이미 가입된 회원입니다.", HttpStatus.CONFLICT),
	VALIDATION_MEMBER("MEMBER_002","회원 가입 입력값이 잘못되었습니다",HttpStatus.CONFLICT);

	private final String code;
	private final String message;
	private final HttpStatus status;
}
