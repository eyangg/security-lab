# Security Lab

Java Servlet/JSP와 Docker Compose를 이용해 구성한 웹 보안약점 실습 프로젝트입니다.  
기존 안전한 SW 제작 교육자료의 실습 흐름인 **정상 동작 확인 → 공격 성공 확인 → 취약 코드 확인 → 시큐어코딩 적용 → 재빌드 → 방어 성공 확인** 구조를 따르며, SQL 삽입/XSS 외의 확장 시나리오로 IDOR, CSRF, SSRF, 파일 업로드 취약점을 구현했습니다.

---

## 1. 프로젝트 개요

본 프로젝트는 웹 애플리케이션에서 자주 발생하는 보안약점을 실제 서비스 기능처럼 구성하여 실습할 수 있도록 만든 교육용 환경입니다.

구현된 시나리오는 다음 4가지입니다.

| 번호 | 시나리오 | 실습 기능 | 핵심 취약점 |
|---|---|---|---|
| 1 | IDOR | 주문 상세 조회 | 객체 소유자 검증 누락 |
| 2 | CSRF | 이메일 변경 | 요청 위조 방지 토큰 검증 누락 |
| 3 | SSRF | 링크 미리보기 | 사용자 입력 URL을 서버가 검증 없이 요청 |
| 4 | 파일 업로드 취약점 | 프로필 이미지 업로드 | 파일 형식 검증 및 저장 경로 통제 누락 |

---

## 2. 실행 환경

| 항목 | 내용 |
|---|---|
| Language | Java 17 |
| Web | Servlet/JSP |
| WAS | Apache Tomcat 9 |
| Build | Maven |
| Container | Docker Compose |
| Main URL | `http://localhost:8080/security-lab/` |
| CSRF Attacker URL | `http://localhost:9090/csrf_attack.html` |

---

## 3. 프로젝트 구조

```text
security-lab/
├── attacker-site/
│   └── csrf_attack.html
├── internal-admin/
│   └── admin-status.html
├── lab-payloads/
│   ├── proof.html
│   └── 정상이미지.jpg
├── patch-guide/
│   ├── ChangeEmailSafeServlet_old.java.txt
│   ├── ChangeEmailVulnServlet_old.java.txt
│   ├── CsrfSafeFormServlet_old.java.txt
│   ├── FileUploadSafeServlet_old.java.txt
│   ├── FileUploadVulnServlet_old.java.txt
│   ├── IDOR_PATCH.md
│   ├── InternalAdminServlet_old.java.txt
│   ├── OrderDetailServlet_old.java.txt
│   ├── OrderListServlet_old.java.txt
│   ├── SsrfPreviewSafeServlet_old.java.txt
│   └── SsrfPreviewVulnServlet_old.java.txt
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/securitylab/
│       │       ├── ChangeEmailServlet.java
│       │       ├── CsrfProfileServlet.java
│       │       ├── FileUploadServlet.java
│       │       ├── IdorOrderDetailServlet.java
│       │       ├── LoginServlet.java
│       │       ├── LogoutServlet.java
│       │       ├── Order.java
│       │       ├── OrderListServlet.java
│       │       ├── OrderRepository.java
│       │       ├── PublicNewsServlet.java
│       │       ├── ResetEmailServlet.java
│       │       ├── SsrfLabServlet.java
│       │       ├── SsrfPreviewServlet.java
│       │       ├── UploadLabServlet.java
│       │       └── UserProfileRepository.java
│       └── webapp/
│           ├── WEB-INF/
│           │   └── web.xml
│           ├── home.jsp
│           ├── index.jsp
│           └── login.jsp
├── Dockerfile
├── REPORT_GUIDE.md
├── TEST_CHECKLIST.md
├── code_bundle.md
├── docker-compose.yml
└── pom.xml
```

---

## 4. 실행 방법

### 4.1 Docker 실행

프로젝트 루트에서 다음 명령어를 실행합니다.

```cmd
docker compose up --build
```

### 4.2 접속

브라우저에서 다음 주소로 접속합니다.

```text
http://localhost:8080/security-lab/
```

### 4.3 테스트 계정

| 계정 | 비밀번호 |
|---|---|
| alice | alice1234 |
| bob | bob1234 |

---

### 4.4 보고서 및 테스트 문서

개인연구 보고서 작성과 실습 증빙 정리를 위해 다음 문서를 함께 사용합니다.

| 문서 | 용도 |
|---|---|
| `REPORT_GUIDE.md` | 개인연구 보고서 작성 형식과 시나리오별 분석 항목 |
| `TEST_CHECKLIST.md` | 정상 동작, 공격 성공, 방어 성공 확인 체크리스트 |

---

## 5. Docker Compose 구성

```text
web-app
```

Tomcat 기반 실습 웹 애플리케이션입니다.  
외부에서 `localhost:8080`으로 접근합니다.

```text
attacker-site
```

CSRF 공격자 페이지를 제공하는 nginx 컨테이너입니다.  
외부에서 `localhost:9090`으로 접근합니다.

```text
internal-admin
```

SSRF 실습용 내부 관리자 서비스입니다.  
외부 포트를 열지 않기 때문에 브라우저에서 직접 접근할 수 없습니다.  
단, 같은 Docker 네트워크 내부의 `web-app` 컨테이너는 다음 주소로 접근할 수 있습니다.

```text
http://internal-admin/admin-status.html
```

---

## 6. 시나리오별 실습 방법

## 6.1 IDOR

### 실습 목적

IDOR는 사용자가 직접 참조 가능한 객체 ID를 조작했을 때, 서버가 객체 소유자를 검증하지 않아 다른 사용자의 데이터가 노출되는 취약점입니다.

### 정상 동작

alice로 로그인 후 IDOR 메뉴를 클릭하면 주문 목록으로 이동합니다.

```text
/orders
```

목록에서 alice의 주문 상세를 조회하면 다음 주소로 이동합니다.

```text
/order?id=1001
```

alice의 주문 정보가 정상적으로 조회됩니다.

```text
주문 ID: 1001
주문 소유자: alice
상품명: 노트북
```

### 공격 동작

주소창에서 `id=1001`을 `id=1002`로 변경합니다.

```text
/order?id=1002
```

취약 코드 상태에서는 bob의 주문 정보가 노출됩니다.

```text
주문 ID: 1002
주문 소유자: bob
상품명: 스마트폰
```

### 취약 코드 위치

파일:

```text
src/main/java/com/example/securitylab/IdorOrderDetailServlet.java
```

취약 코드:

```java
Order order = OrderRepository.findByOrderId(orderId);
```

현재는 `orderId`만으로 주문을 조회하고, 현재 로그인 사용자와 주문 소유자가 같은지 확인하지 않습니다.

### 시큐어코딩 적용

`PrintWriter out = response.getWriter();` 아래에 다음 코드를 추가합니다.

```java
if (order != null && !loginUserId.equals(order.getOwnerId())) {
    showForbiddenPage(request, response, out);
    return;
}
```

### 방어 확인

Docker를 재빌드한 뒤 같은 URL로 다시 접근합니다.

```text
/order?id=1002
```

`403 Forbidden` 화면이 출력되면 방어 성공입니다.

---

## 6.2 CSRF

### 실습 목적

CSRF는 사용자가 정상 사이트에 로그인한 상태를 공격자가 악용하여, 사용자의 의도와 무관한 요청을 서버에 전송하게 만드는 취약점입니다.

### 정상 사이트

```text
http://localhost:8080/security-lab/csrf/profile
```

### 공격자 사이트

```text
http://localhost:9090/csrf_attack.html
```

### 공격 동작

1. alice로 로그인합니다.
2. CSRF 메뉴에서 현재 이메일을 확인합니다.
3. 공격자 페이지를 엽니다.
4. 공격자 페이지가 이메일 변경 요청을 자동 제출합니다.
5. alice의 이메일이 다음 값으로 변경되면 공격 성공입니다.

```text
attacker@test.com
```

### 취약 코드 위치

파일:

```text
src/main/java/com/example/securitylab/ChangeEmailServlet.java
```

취약 코드:

```java
UserProfileRepository.updateEmail(userId, newEmail);
```

현재는 로그인 여부만 확인하고, 요청이 정상 페이지에서 생성되었는지 검증하지 않습니다.

### 시큐어코딩 적용

`ChangeEmailServlet.java`에서 주석 처리된 CSRF 토큰 검증 코드를 활성화합니다.

```java
String sessionToken = (String) session.getAttribute("csrfToken");
String requestToken = request.getParameter("csrfToken");

if (sessionToken == null || requestToken == null || !sessionToken.equals(requestToken)) {
    showForbiddenPage(request, response);
    return;
}
```

그리고 `CsrfProfileServlet.java`에서 CSRF 토큰 생성 및 hidden input 출력을 활성화합니다.

```java
String csrfToken = java.util.UUID.randomUUID().toString();
session.setAttribute("csrfToken", csrfToken);
```

```java
out.println("<input type='hidden' name='csrfToken' value='" + csrfToken + "'>");
```

### 방어 확인

Docker를 재빌드한 뒤 공격자 페이지를 다시 엽니다.

```text
http://localhost:9090/csrf_attack.html
```

CSRF 토큰이 없어서 `403 Forbidden`이 출력되면 방어 성공입니다.

---

## 6.3 SSRF

### 실습 목적

SSRF는 사용자가 입력한 URL을 서버가 대신 요청하는 기능에서 발생합니다. 사용자의 브라우저는 직접 접근할 수 없는 내부 주소라도, 서버가 내부망에 접근할 수 있다면 공격자가 서버를 통해 내부 정보를 가져올 수 있습니다.

### 정상 URL

```text
http://localhost:8080/security-lab/public/news
```

호환 URL로 다음 주소도 사용할 수 있습니다.

```text
http://localhost:8080/security-lab/ssrf/public-news
```

### 공격 URL

```text
http://internal-admin/admin-status.html
```

이 주소는 브라우저 주소창에 직접 입력하면 접근할 수 없습니다.  
하지만 `web-app` 컨테이너는 Docker 내부 네트워크에서 `internal-admin` 컨테이너에 접근할 수 있습니다.

### 정상 동작

1. SSRF 메뉴를 클릭합니다.
2. LinkShare 게시글 작성 화면이 열립니다.
3. URL 입력칸에 정상 뉴스 URL을 입력합니다.

```text
http://localhost:8080/security-lab/public/news
```

4. 뉴스 미리보기 카드가 생성되면 정상 동작입니다.

### 공격 동작

URL 입력칸에 내부 관리자 URL을 입력합니다.

```text
http://internal-admin/admin-status.html
```

내부 관리자 대시보드가 결과 화면에 노출되면 공격 성공입니다.

노출되는 더미 정보 예시는 다음과 같습니다.

```text
DB_PASSWORD=FAKE_DB_PASSWORD_FOR_LAB
AWS_SECRET_ACCESS_KEY=FAKE_AWS_SECRET_KEY_FOR_LAB
backupToken=INTERNAL-BACKUP-2026
```

### 취약 코드 위치

파일:

```text
src/main/java/com/example/securitylab/SsrfPreviewServlet.java
```

취약 코드:

```java
FetchResult result = fetchUrl(targetUrl);
```

현재는 사용자가 입력한 URL을 검증하지 않고 서버가 그대로 요청합니다.

### 시큐어코딩 적용

주석 처리된 allowlist 검증 코드를 활성화합니다.

```java
if (!isAllowedUrl(targetUrl)) {
    showForbiddenPage(request, response, targetUrl);
    return;
}
```

허용 URL은 다음과 같이 제한합니다.

```java
private boolean isAllowedUrl(String targetUrl) {
    return "http://localhost:8080/security-lab/public/news".equals(targetUrl)
            || "http://localhost:8080/security-lab/ssrf/public-news".equals(targetUrl);
}
```

### 방어 확인

Docker를 재빌드한 뒤 내부 관리자 URL을 다시 입력합니다.

```text
http://internal-admin/admin-status.html
```

`403 Forbidden`이 출력되면 방어 성공입니다.

---

## 6.4 파일 업로드 취약점

### 실습 목적

파일 업로드 취약점은 이미지 업로드 기능에서 파일 확장자, MIME 타입, 파일 시그니처, 저장 위치 등을 검증하지 않을 때 발생합니다.

### 정상 동작

1. 파일 업로드 메뉴에 접속합니다.
2. 정상 이미지 파일을 업로드합니다.
3. 프로필 이미지가 변경되면 정상 동작입니다.

### 공격 동작

실습용 `lab-payloads/proof.html` 파일을 업로드합니다.

```html
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Upload Proof</title>
</head>
<body>
    <h1>This is not an image file, but it was uploaded.</h1>
    <p>File upload vulnerability proof page.</p>
</body>
</html>
```

취약 코드 상태에서는 이미지가 아닌 HTML 파일도 `/uploads` 경로에 저장되고 직접 접근할 수 있습니다.

```text
http://localhost:8080/security-lab/uploads/proof.html
```

### 취약 코드 위치

파일:

```text
src/main/java/com/example/securitylab/FileUploadServlet.java
```

취약 코드:

```java
File savedFile = new File(uploadDir, submittedFileName);
filePart.write(savedFile.getAbsolutePath());
```

현재는 사용자가 업로드한 파일명을 그대로 사용하고, 웹에서 직접 접근 가능한 `/uploads` 경로에 저장합니다.

### 시큐어코딩 적용

주석 처리된 파일 검증 코드를 활성화합니다.

```java
String extension = getExtension(submittedFileName);

if (!isAllowedExtension(extension) || !hasValidImageSignature(filePart, extension)) {
    showForbiddenPage(request, response, submittedFileName);
    return;
}
```

적용 후에는 `jpg`, `jpeg`, `png`, `gif` 확장자와 실제 이미지 파일 시그니처만 허용합니다.

### 방어 확인

Docker를 재빌드한 뒤 `lab-payloads/proof.html`을 다시 업로드합니다.  
`403 Forbidden`이 출력되면 방어 성공입니다.

---

## 7. 데이터 저장 방식

본 프로젝트는 별도 DB를 사용하지 않습니다.

| 데이터 | 저장 위치 |
|---|---|
| 로그인 계정 | `LoginServlet.java` |
| 주문 데이터 | `OrderRepository.java` |
| 이메일 정보 | `UserProfileRepository.java` |
| 업로드 파일 | Tomcat 웹 애플리케이션의 `/uploads` 경로 |

실습 단순화를 위해 사용자, 주문, 이메일 정보는 Java `Map` 기반 메모리 저장소로 관리합니다.  
서버 또는 컨테이너가 재시작되면 메모리 데이터는 초기화됩니다.

---

## 8. 재빌드 방법

코드를 수정한 뒤에는 다음 명령어를 실행합니다.

```cmd
docker compose down
docker compose up --build
```

---

## 9. 발표/보고서 작성 시 설명 포인트

### 공통 흐름

각 시나리오는 다음 순서로 설명합니다.

```text
1. 실습 페이지 접속
2. 정상 동작 확인
3. 공격 입력 또는 공격 페이지 실행
4. 공격 성공 확인
5. 취약 코드 위치 확인
6. 시큐어코딩 적용
7. Docker 재빌드
8. 같은 공격 재시도
9. 방어 성공 확인
```

### 교육자료와의 차이

기존 교육자료의 `compile.sh` 대신 본 프로젝트는 Docker Compose 재빌드 명령을 사용합니다.

```cmd
docker compose down
docker compose up --build
```

### DB 관련 설명

본 프로젝트는 SQL 삽입 실습이 아니므로 DB를 사용하지 않고, 취약점 흐름을 명확히 보여주기 위해 Java Map 기반 메모리 저장소를 사용했습니다.

---

## 10. 주의사항

- 이 프로젝트는 교육용 실습 환경입니다.
- 실제 서비스에 배포하면 안 됩니다.
- `FAKE_DB_PASSWORD_FOR_LAB`, `FAKE_AWS_SECRET_KEY_FOR_LAB` 등은 모두 실습용 더미 값입니다.
- 실제 비밀번호, 토큰, API 키를 코드나 HTML에 넣으면 안 됩니다.
- `lab-payloads/proof.html`은 악성 파일이 아니라 이미지가 아닌 파일도 업로드되는지 확인하기 위한 무해한 증명 파일입니다.

---

## 제출용 압축본 안내

이 압축본은 개인연구 중간 제출을 위해 원본 프로젝트를 복사하여 정리한 제출용 패키지이다.
원본 개발 폴더의 실행 산출물과 개인 IDE 설정 파일은 제외하고, 교수자 또는 평가자가 프로젝트를 다시 빌드하고 실행하는 데 필요한 소스 코드와 실습 자료를 포함하였다.

### 포함 항목

- `src/`: Java Servlet/JSP 소스 코드 및 web.xml
- `pom.xml`: Maven 빌드 설정
- `Dockerfile`, `docker-compose.yml`: Docker 기반 실행 환경
- `attacker-site/`: CSRF 공격자 페이지
- `internal-admin/`: SSRF 실습용 내부 관리자 리소스
- `lab-payloads/`: 파일 업로드 실습용 정상/공격 파일
- `patch-guide/`: 보안 수정 참고 자료
- `REPORT_GUIDE.md`, `TEST_CHECKLIST.md`: 보고서 작성 및 실습 검증 참고 문서

### 제외 항목

- `target/`: Maven 빌드 결과물
- `.git/`: Git 저장소 이력
- `.vscode/`, `.agents/`: 개인 개발 환경 설정
- 임시 ZIP 파일, 백업 DOCX 파일, 실행 중 생성되는 업로드 결과물

### 실행 방법

```cmd
cd security-lab
docker compose up -d --build
```

실행 후 브라우저에서 다음 주소로 접속한다.

```text
http://localhost:8080/security-lab/
```

CSRF 공격자 페이지는 다음 주소에서 확인할 수 있다.

```text
http://localhost:9090/csrf_attack.html
```

본 프로젝트는 교육용 실습 환경이므로 기본 상태에서는 취약 동작이 재현되도록 구성되어 있다.
각 시나리오의 Servlet 내부에 주석 처리된 방어 코드와 보조 메서드가 포함되어 있으며, 학습자는 해당 코드를 활성화한 뒤 재빌드하여 방어 성공 여부를 확인할 수 있다.