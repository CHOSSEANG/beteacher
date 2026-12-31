package icd3.commerce.beteacher.controller;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class SignInResponse {

	private String accessToken;
	private String refreshToken;
	private Long memberId;
	private String name;
}
