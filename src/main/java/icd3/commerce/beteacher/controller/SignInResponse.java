package icd3.commerce.beteacher.controller;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class SignInResponse {

	String accessToken;
	String refreshToken;
	Long memberId;
	String name;
}
