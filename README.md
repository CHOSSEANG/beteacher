# beteacher

강의나 책을 공부한 뒤, **키워드 중심의 셀프 테스트**로 기억을 꺼내 복기할 수 있도록 만든 학습 보조 백엔드 프로젝트입니다.

> 현재 **개발 진행 중**인 개인 사이드 프로젝트입니다.

## 개발 배경

- 학습 내용을 장기기억으로 남기려면 배운 내용을 스스로 꺼내어 설명하고 테스트해 보는 과정이 효과적입니다.
- 실전 프로젝트로 모든 학습 내용을 단기간에 다루기는 어렵기 때문에, 완강/완독 후 **키워드를 보고 직접 노트를 작성하며 복기**하는 프로그램을 만들고자 했습니다.

## 기술 스택

| 구분 | 사용 기술 |
| --- | --- |
| Language | Java 17 |
| Framework | Spring Boot 3.5.6 |
| Data | Spring Data JPA, Spring Data JDBC, H2 (개발용), MySQL Connector |
| Security | Spring Security (`BCryptPasswordEncoder`, Form Login) |
| Validation | Spring Validation |
| Build / Tool | Gradle, Lombok, Spring Boot DevTools |
| Frontend (예정) | Flutter |

## 현재 구현 현황

### 도메인 모델
- `Member`: 회원 정보 (이메일 중복 방지, `Role`: `USER` / `ADMIN`)
- `Category`: 학습 분류 (예: 강의, 책, 기술 스택별 구분)
- `Keyword`: 학습 키워드 및 내용
- `Note`: 키워드별 셀프 테스트 작성 노트 (`content`, `aiFeedback`, `selfFeedback`, 작성 시각)

### API 및 기능
- **회원 (`MemberController`)**
  - `POST /signup`: 회원가입 (입력값 검증, 이메일 중복 확인, 비밀번호 BCrypt 암호화)
- **키워드 (`KeywordController`)**
  - `POST /keyword/save`: 키워드 저장
  - `POST /keyword/update`: 키워드 수정
  - `GET /keyword/find?keywordId={id}`: 단건 조회
  - `GET /keyword/findAll`: 전체 조회
- **공통 / 보안**
  - `SecurityConfig`: `/`, `/login`, `/signup`, `/h2-console` 허용, 그 외 요청 인증 필요
  - `GlobalExceptionHandler`: `@Valid` 검증 실패 시 공통 `ErrorResponse` 반환 (`ErrorCode` 확장 진행 중)
- **작업 중**
  - `CategoryController`, `NoteController` 엔드포인트 연결 (Service·Repository 기본 구조 구현 완료)

## 향후 계획

- 다중 depth 카테고리 지원 및 카테고리/노트 API 완성
- 키워드별 마크다운 셀프 테스트 노트 및 날짜·시간별 히스토리 조회
- 셀프 테스트 노트 AI 피드백 / 셀프 피드백 기능
- Flutter 클라이언트 연동
