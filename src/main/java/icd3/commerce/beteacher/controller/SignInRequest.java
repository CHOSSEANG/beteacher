package icd3.commerce.beteacher.controller;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class SignInRequest {

	@NotBlank
	@Email
	private String email;

	@NotBlank
	private String password;
}
