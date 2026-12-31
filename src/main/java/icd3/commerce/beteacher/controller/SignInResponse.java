package icd3.commerce.beteacher.controller;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class SignInResponse {

	String accessToken;
	String refreshToken;
	Long memberId;
	String name;
}
