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
                현재 로그인 사용자: <%= userId %>
            </div>

            <h1 class="title">웹 보안약점 실습</h1>
            <p class="subtitle">
                취약한 기능을 직접 실행하고, 코드 수정 후 방어 성공 여부를 확인하는 교육용 실습 환경입니다.
            </p>

            <h2 class="section-title">실습 메뉴</h2>

            <div class="menu-grid">

                <a class="menu-card" href="<%= request.getContextPath() %>/orders">
                    <div class="menu-number">01</div>
                    <div class="menu-title">IDOR</div>
                    <div class="menu-desc">
                        주문 상세 페이지에서 orderId 값을 변경하여 다른 사용자의 주문 정보 접근 가능 여부를 확인합니다.
                    </div>
                </a>

                <a class="menu-card" href="<%= request.getContextPath() %>/csrf/profile">
                    <div class="menu-number">02</div>
                    <div class="menu-title">CSRF</div>
                    <div class="menu-desc">
                        공격자 페이지가 로그인 사용자의 이메일 변경 요청을 위조할 수 있는지 확인합니다.
                    </div>
                </a>

                <a class="menu-card" href="<%= request.getContextPath() %>/ssrf">
                    <div class="menu-number">03</div>
                    <div class="menu-title">SSRF</div>
                    <div class="menu-desc">
                        URL 미리보기 기능을 통해 서버가 내부 관리자 페이지에 접근하는지 확인합니다.
                    </div>
                </a>

                <a class="menu-card" href="<%= request.getContextPath() %>/upload">
                    <div class="menu-number">04</div>
                    <div class="menu-title">파일 업로드 취약점</div>
                    <div class="menu-desc">
                        이미지가 아닌 파일이 업로드되고 웹에서 직접 접근 가능한지 확인합니다.
                    </div>
                </a>

            </div>

            <div class="logout-area">
                <a class="logout-btn" href="<%= request.getContextPath() %>/logout">로그아웃</a>
            </div>
        </div>
    </div>

</body>
</html>
