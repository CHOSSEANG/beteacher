package icd3.commerce.beteacher.controller;

import icd3.commerce.beteacher.entity.Member;
import icd3.commerce.beteacher.entity.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class MemberJoinRequest {

	@NotBlank(message = "이메일은 필수입니다.")
	@Email(message = "이메일 형식이 아닙니다.")
	private String email;

	@NotBlank(message = "비밀번호는 필수입니다.")
	@Size(min = 8, max = 20, message = "비밀번호는 8자 이상 20자 이하여야 합니다.")
	@Pattern(
		regexp = "^(?=.*[a-zA-Z])(?=.*[0-9])(?=.*[!@#$%^&*()_+]).*$",
		message = "비밀번호는 영문, 숫자, 특수문자를 모두 포함해야 합니다."
	)
	private String password;

	@NotBlank(message = "비밀번호 확인은 필수입니다.")
	@Size(min = 8, max = 20, message = "비밀번호는 8자 이상 20자 이하여야 합니다.")
	@Pattern(
		regexp = "^(?=.*[a-zA-Z])(?=.*[0-9])(?=.*[!@#$%^&*()_+]).*$",
		message = "비밀번호는 영문, 숫자, 특수문자를 모두 포함해야 합니다."
	)
	private String passwordCheck;

	@NotBlank(message = "이름은 필수입니다.")
	private String name;

	public Member toEntity() {
		return Member.builder()
			.email(email)
			.password(password)
			.name(name)
			.role(Role.USER)
			.build();
	}
}
