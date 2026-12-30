package icd3.commerce.beteacher.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import icd3.commerce.beteacher.controller.MemberJoinRequest;
import icd3.commerce.beteacher.entity.Member;
import icd3.commerce.beteacher.repository.MemberRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class MemberService {

	private final MemberRepository memberRepository;
	private final PasswordEncoder passwordEncoder;

	public Member findByUsername(String username) {
		return memberRepository.findByName(username);
	}

	public Member findById(Long id) {
		return memberRepository.findById(id).orElse(null);
	}

	public Member save(Member member) {
		return memberRepository.save(member);
	}

	public Member signUp(MemberJoinRequest request) {
		validateDuplicateMember(request);

		String encodedPassword = passwordEncoder.encode(request.getPassword());

		Member member = request.toEntity(encodedPassword);

		return memberRepository.save(member);
	}

	private void validateDuplicateMember(MemberJoinRequest request){
		Member findMember = memberRepository.findByEmail(request.getEmail());
		if(findMember != null){
			throw new IllegalStateException("이미 가입된 회원입니다.");
		}
	}

	public Member update(Member member) {
		return memberRepository.save(member);
	}

	public String delete(Member member) {
		memberRepository.delete(member);
		return "Deleted";
	}
}
