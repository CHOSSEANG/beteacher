package icd3.commerce.beteacher.controller;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor(staticName = "of")
public class SignInResponse {

	private String accessToken;
	private String refreshToken;
	private Long memberId;
	private String name;
}
