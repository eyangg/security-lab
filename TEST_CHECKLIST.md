# Security Lab 테스트 체크리스트

본 문서는 `security-lab`의 4가지 보안 실습 시나리오가 브라우저에서 정상적으로 재현되는지 확인하기 위한 체크리스트입니다.

---

## 1. 실행 전 확인

| 확인 항목 | 기대 결과 | 체크 |
|---|---|---|
| Docker Desktop 실행 | Docker Engine이 실행 중이어야 함 | [ ] |
| 프로젝트 루트 이동 | `D:\security-lab-work\security-lab` | [ ] |
| 컨테이너 빌드 | `docker compose up -d --build` 성공 | [ ] |
| 메인 페이지 접속 | `http://localhost:8080/security-lab/` 접속 가능 | [ ] |
| 공격자 페이지 접속 | `http://localhost:9090/csrf_attack.html` 접속 가능 | [ ] |

실행 명령:

```cmd
cd /d D:\security-lab-work\security-lab
docker compose up -d --build
```

재빌드 명령:

```cmd
docker compose down
docker compose up -d --build
```

---

## 2. 로그인 확인

| 확인 항목 | 기대 결과 | 체크 |
|---|---|---|
| `/login.jsp` 접속 | 로그인 폼 표시 | [ ] |
| alice 로그인 | `alice / alice1234` 로그인 성공 | [ ] |
| bob 로그인 | `bob / bob1234` 로그인 성공 | [ ] |
| 로그아웃 | `/logout` 요청 후 메인 페이지 이동 | [ ] |
| 비로그인 접근 제한 | 실습 페이지 접근 시 로그인 페이지로 이동 | [ ] |

---

## 3. IDOR 체크리스트

| 단계 | 테스트 | 기대 결과 | 체크 |
|---|---|---|---|
| 정상 동작 | alice 로그인 후 `/orders` 접속 | alice 주문 목록 표시 | [ ] |
| 정상 상세 | `/order?id=1001` 접속 | alice 주문 정보 표시 | [ ] |
| 공격 입력 | `/order?id=1002` 접속 | bob 주문 정보 노출 | [ ] |
| 공격 성공 문구 | 상세 화면 확인 | 다른 사용자 주문 정보 노출 안내 표시 | [ ] |
| 취약 코드 확인 | `IdorOrderDetailServlet.java` 확인 | `findByOrderId(orderId)` 위치 확인 | [ ] |
| 안전 코드 적용 | 소유자 비교 코드 추가 | 타인 주문 접근 시 차단 로직 추가 | [ ] |
| 재빌드 | Docker 재빌드 | 변경 코드 반영 | [ ] |
| 방어 확인 | `/order?id=1002` 재접속 | `403 Forbidden` 출력 | [ ] |

---

## 4. CSRF 체크리스트

| 단계 | 테스트 | 기대 결과 | 체크 |
|---|---|---|---|
| 정상 페이지 | `/csrf/profile` 접속 | 현재 이메일 표시 | [ ] |
| 초기화 | 이메일 초기화 버튼 클릭 | 기본 이메일로 복구 | [ ] |
| 공격 페이지 | `http://localhost:9090/csrf_attack.html` 접속 | 이메일 변경 요청 자동 전송 | [ ] |
| 공격 성공 | `/csrf/profile` 재확인 | `attacker@test.com`으로 변경 | [ ] |
| 취약 코드 확인 | `ChangeEmailServlet.java` 확인 | token 검증 없이 `updateEmail` 실행 | [ ] |
| 안전 코드 적용 | CSRF token 생성 및 검증 코드 추가 | 세션 token과 요청 token 비교 | [ ] |
| 재빌드 | Docker 재빌드 | 변경 코드 반영 | [ ] |
| 방어 확인 | 공격자 페이지 재접속 | `403 Forbidden` 출력 | [ ] |

---

## 5. SSRF 체크리스트

| 단계 | 테스트 | 기대 결과 | 체크 |
|---|---|---|---|
| 실습 페이지 | `/ssrf` 접속 | 링크 입력 폼 표시 | [ ] |
| 정상 입력 | `http://localhost:8080/security-lab/public/news` 입력 | 공개 뉴스 미리보기 표시 | [ ] |
| 호환 정상 입력 | `http://localhost:8080/security-lab/ssrf/public-news` 입력 | 공개 뉴스 미리보기 표시 | [ ] |
| 공격 입력 | `http://internal-admin/admin-status.html` 입력 | 내부 관리자 응답 노출 | [ ] |
| 공격 성공 정보 | 결과 화면 확인 | `FAKE_DB_PASSWORD_FOR_LAB`, `INTERNAL-BACKUP-2026` 등 표시 | [ ] |
| 취약 코드 확인 | `SsrfPreviewServlet.java` 확인 | `fetchUrl(targetUrl)` 위치 확인 | [ ] |
| 안전 코드 적용 | URL 검증 코드 활성화 | 허용되지 않은 URL 차단 | [ ] |
| 재빌드 | Docker 재빌드 | 변경 코드 반영 | [ ] |
| 방어 확인 | 내부 관리자 URL 재입력 | `403 Forbidden` 출력 | [ ] |

---

## 6. 파일 업로드 체크리스트

| 단계 | 테스트 | 기대 결과 | 체크 |
|---|---|---|---|
| 실습 페이지 | `/upload` 접속 | 파일 업로드 폼 표시 | [ ] |
| 정상 파일 | `lab-payloads/정상이미지.jpg` 업로드 | 이미지 업로드 성공 | [ ] |
| 공격 파일 | `lab-payloads/proof.html` 업로드 | HTML 파일 업로드 성공 | [ ] |
| 직접 접근 | `/uploads/proof.html` 접속 | 업로드된 HTML 파일 열림 | [ ] |
| 공격 성공 문구 | 결과 화면 확인 | 이미지가 아닌 파일 업로드 성공 안내 표시 | [ ] |
| 취약 코드 확인 | `FileUploadServlet.java` 확인 | 원본 파일명으로 `/uploads` 저장 코드 확인 | [ ] |
| 안전 코드 적용 | 확장자 및 파일 시그니처 검증 코드 활성화 | 이미지 외 파일 차단 | [ ] |
| 재빌드 | Docker 재빌드 | 변경 코드 반영 | [ ] |
| 방어 확인 | `proof.html` 재업로드 | `403 Forbidden` 출력 | [ ] |

---

## 7. 제출 전 최종 확인

| 확인 항목 | 기대 결과 | 체크 |
|---|---|---|
| README 실행 방법 | 실제 명령어와 일치 | [ ] |
| 프로젝트 구조 | 실제 파일 구조와 일치 | [ ] |
| URL 매핑 | `web.xml` 기준으로 동작 | [ ] |
| 취약 기본 상태 | 수정 전에는 공격 성공 | [ ] |
| 방어 적용 후 상태 | 수정 후에는 공격 차단 | [ ] |
| 보고서 증빙 | 정상/공격/방어 화면 캡처 포함 | [ ] |
| 빌드 확인 | `mvn clean package` 성공 | [ ] |

