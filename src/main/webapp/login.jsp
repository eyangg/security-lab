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
            <h1 class="title">로그인</h1>
            <p class="subtitle">
                웹 보안약점 실습을 진행하기 위해 테스트 계정으로 로그인합니다.
            </p>

            <%
                String error = request.getParameter("error");
                if ("1".equals(error)) {
            %>
                <div class="error-box">
                    아이디 또는 비밀번호가 올바르지 않습니다.
                </div>
            <%
                }
            %>

            <form action="<%= request.getContextPath() %>/login" method="post">
                <div class="form-group">
                    <label for="userId">아이디</label>
                    <input type="text" id="userId" name="userId" placeholder="아이디를 입력하세요" autocomplete="username">
                </div>

                <div class="form-group">
                    <label for="password">비밀번호</label>
                    <input type="password" id="password" name="password" placeholder="비밀번호를 입력하세요" autocomplete="current-password">
                </div>

                <button class="login-btn" type="submit">로그인</button>
            </form>

            <div class="test-account">
                <div class="test-account-title">테스트 계정</div>
                <ul>
                    <li><strong>alice</strong> / alice1234</li>
                    <li><strong>bob</strong> / bob1234</li>
                </ul>
            </div>

            <div class="nav">
                <a href="<%= request.getContextPath() %>/index.jsp">메인으로</a>
            </div>
        </div>
    </div>

</body>
</html>