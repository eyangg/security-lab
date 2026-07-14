package com.example.securitylab;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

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
                 * [시큐어코딩 적용 위치]
                 *
                 * 방어 적용 시 아래 코드를 활성화하고,
                 * 이메일 변경 form에 hidden csrfToken input을 추가한다.
                 *
                 * String csrfToken = java.util.UUID.randomUUID().toString();
                 * session.setAttribute("csrfToken", csrfToken);
                 */

                PrintWriter out = response.getWriter();

                out.println("<!DOCTYPE html>");
                out.println("<html lang='ko'>");
                out.println("<head>");
                out.println("<meta charset='UTF-8'>");
                out.println("<title>CSRF 실습 - 이메일 변경</title>");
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

                out.println("<div class='top-bar'>CSRF 실습 - 이메일 변경</div>");

                out.println("<div class='container'>");
                out.println("<div class='card'>");

                out.println("<div>");
                out.println("<span class='badge'>현재 로그인 사용자: " + userId + "</span>");
                out.println("</div>");

                out.println("<h2 class='section-title'>현재 이메일</h2>");
                out.println("<div class='info-box'>");
                out.println("<div>현재 계정에 등록된 이메일 주소입니다.</div>");
                out.println("<div class='email-value'>" + email + "</div>");
                out.println("</div>");

                out.println("<h2 class='section-title'>정상 이메일 변경</h2>");
                out.println("<form action='" + request.getContextPath() + "/csrf/change-email-vuln' method='post'>");

                /*
                 * [시큐어코딩 적용 위치]
                 *
                 * 방어 적용 시 아래 hidden input을 추가한다.
                 *
                 * out.println(
                 * \"<input type='hidden' name='csrfToken' value='\" + csrfToken + \"'>\");
                 */

                out.println("<div class='form-row'>");
                out.println("<input type='email' name='newEmail' value='alice-normal@test.com'>");
                out.println("<button type='submit'>이메일 변경</button>");
                out.println("</div>");
                out.println("</form>");

                out.println("<h2 class='section-title'>공격 실습</h2>");
                out.println("<div class='attack-box'>");
                out.println("<p>alice로 로그인한 상태에서 공격자 페이지에 접속하면, 사용자가 직접 입력하지 않아도 이메일 변경 요청이 자동 전송됩니다.</p>");
                out.println("<a class='btn btn-danger' href='http://localhost:9090/csrf_attack.html'>공격자 페이지 열기</a>");
                out.println("</div>");

                out.println("<div class='nav'>");
                out.println("<a class='btn btn-secondary' href='" + request.getContextPath() + "/home.jsp'>홈으로</a>");
                out.println("<form action='" + request.getContextPath() + "/csrf/reset-email' method='post'>");
                out.println("<button class='reset-btn' type='submit'>이메일 초기화</button>");
                out.println("</form>");
                out.println("</div>");

                out.println("</div>");
                out.println("</div>");

                out.println("</body>");
                out.println("</html>");
        }
}
