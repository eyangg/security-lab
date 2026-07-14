package com.example.securitylab;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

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
         * [시큐어코딩 적용 위치]
         *
         * 아래 CSRF 토큰 검증 코드를 추가하면 CSRF 공격을 차단할 수 있다.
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
         * [취약 코드 위치]
         *
         * 문제점:
         * 로그인 여부만 확인하고 이메일 변경 요청을 처리한다.
         * 이 요청이 사용자가 정상 페이지에서 직접 보낸 요청인지 검증하지 않는다.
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
        out.println("<title>CSRF 방어 성공</title>");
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
        out.println("<div class='forbidden'>CSRF 토큰이 없거나 올바르지 않아 요청이 차단되었습니다.</div>");
        out.println("<p><strong>방어 성공:</strong> 공격자 페이지에서 보낸 위조 요청은 서버가 발급한 토큰을 포함하지 못해 차단됩니다.</p>");
        out.println("<div class='nav'>");
        out.println("<a href='" + request.getContextPath() + "/csrf/profile'>CSRF 실습 페이지로</a>");
        out.println("</div>");
        out.println("</div>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}
