package icd3.commerce.beteacher.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import icd3.commerce.beteacher.service.MemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping
public class MemberController {

	private final MemberService memberService;

	@PostMapping("/signup")
	public ResponseEntity<MemberJoinResponse> signUp(@Valid @RequestBody MemberJoinRequest request) {
		return ResponseEntity.ok().body(MemberJoinResponse.from(memberService.signUp(request)));
	}
}
