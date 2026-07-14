<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    String userId = (String) session.getAttribute("userId");
%>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>Security Lab</title>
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
            max-width: 960px;
            margin: 44px auto;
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
            font-size: 34px;
        }

        .subtitle {
            margin: 0 0 30px 0;
            color: #666;
            line-height: 1.6;
        }

        .status-box {
            background: #f8fafc;
            border: 1px solid #e1e7ec;
            border-radius: 10px;
            padding: 18px 20px;
            margin-bottom: 30px;
        }

        .status-box strong {
            color: #0b5f8f;
        }

        .btn {
            display: inline-block;
            padding: 11px 18px;
            background: #0b78b6;
            color: white;
            border-radius: 8px;
            text-decoration: none;
            font-weight: bold;
            margin-top: 12px;
        }

        .btn-secondary {
            background: #6c757d;
        }

        .section-title {
            font-size: 24px;
            margin: 30px 0 20px 0;
            border-left: 6px solid #0b78b6;
            padding-left: 12px;
        }

        .scenario-grid {
            display: grid;
            grid-template-columns: repeat(2, minmax(0, 1fr));
            gap: 16px;
        }

        .scenario {
            border: 1px solid #d9e2ec;
            border-radius: 12px;
            padding: 20px;
            background: #ffffff;
        }

        .scenario-number {
            display: inline-block;
            background: #0b78b6;
            color: white;
            font-weight: bold;
            padding: 5px 10px;
            border-radius: 8px;
            margin-bottom: 12px;
        }

        .scenario-title {
            font-size: 19px;
            font-weight: bold;
            margin-bottom: 8px;
        }

        .scenario-desc {
            color: #666;
            line-height: 1.5;
            font-size: 14px;
        }

        @media (max-width: 700px) {
            .scenario-grid {
                grid-template-columns: 1fr;
            }

            .top-bar {
                padding: 20px 24px;
                font-size: 24px;
            }

            .card {
                padding: 26px;
            }
        }
    </style>
</head>
<body>
    <div class="top-bar">Security Lab</div>

    <div class="container">
        <div class="card">
            <h1 class="title">웹 보안약점 실습</h1>
            <p class="subtitle">
                취약한 기능을 실행하고, 코드를 직접 수정한 뒤 재빌드하여 방어 성공 여부를 확인하는 교육용 실습 환경입니다.
            </p>

            <div class="status-box">
    <%
        if (userId == null) {
    %>
                <p>현재 로그인 상태가 아닙니다.</p>
                <a class="btn" href="<%= request.getContextPath() %>/login.jsp">로그인</a>
    <%
        } else {
    %>
                <p>현재 로그인 사용자: <strong><%= userId %></strong></p>
                <a class="btn" href="<%= request.getContextPath() %>/home.jsp">홈으로 이동</a>
                <a class="btn btn-secondary" href="<%= request.getContextPath() %>/logout">로그아웃</a>
    <%
        }
    %>
            </div>

            <h2 class="section-title">실습 시나리오</h2>
            <div class="scenario-grid">
                <div class="scenario">
                    <div class="scenario-number">01</div>
                    <div class="scenario-title">IDOR</div>
                    <div class="scenario-desc">주문 ID 조작으로 다른 사용자의 주문 정보 접근 가능 여부를 확인합니다.</div>
                </div>
                <div class="scenario">
                    <div class="scenario-number">02</div>
                    <div class="scenario-title">CSRF</div>
                    <div class="scenario-desc">공격자 페이지가 로그인 사용자의 이메일 변경 요청을 위조하는지 확인합니다.</div>
                </div>
                <div class="scenario">
                    <div class="scenario-number">03</div>
                    <div class="scenario-title">SSRF</div>
                    <div class="scenario-desc">URL 미리보기 기능으로 서버가 내부 자원에 접근하는지 확인합니다.</div>
                </div>
                <div class="scenario">
                    <div class="scenario-number">04</div>
                    <div class="scenario-title">파일 업로드 취약점</div>
                    <div class="scenario-desc">이미지가 아닌 파일이 업로드되고 웹에서 직접 접근 가능한지 확인합니다.</div>
                </div>
            </div>
        </div>
    </div>
</body>
</html>
