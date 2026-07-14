package com.example.securitylab;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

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
            orderIdParam = request.getParameter("id");
        }

        if (orderIdParam == null || orderIdParam.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "orderId 또는 id 파라미터가 필요합니다.");
            return;
        }

        int orderId = Integer.parseInt(orderIdParam);

        /*
         * [취약 코드 위치]
         *
         * 문제점:
         * orderId만으로 주문 정보를 조회한다.
         * 현재 로그인한 사용자(loginUserId)와 주문 소유자(ownerId)가 같은지 확인하지 않는다.
         */
        Order order = OrderRepository.findByOrderId(orderId);

        PrintWriter out = response.getWriter();

        /*
         * [시큐어코딩 적용 위치]
         *
         * 아래 인가 검증 코드를 추가하면 IDOR 공격을 차단할 수 있다.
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
        out.println("<title>IDOR 실습 - 주문 상세</title>");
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

        out.println("<div class='top-bar'>IDOR 실습 - 주문 상세</div>");

        out.println("<div class='container'>");
        out.println("<div class='card'>");

        out.println("<div class='meta'>현재 로그인 사용자: " + loginUserId + "</div>");

        if (order == null) {
            out.println("<h2 class='section-title'>조회 결과</h2>");
            out.println("<p>해당 주문이 존재하지 않습니다.</p>");
        } else {
            out.println("<h2 class='section-title'>주문 정보</h2>");

            out.println("<table class='info-table'>");
            out.println("<tr>");
            out.println("<th>주문 ID</th>");
            out.println("<td>" + order.getOrderId() + "</td>");
            out.println("</tr>");

            out.println("<tr>");
            out.println("<th>주문 소유자</th>");
            out.println("<td>" + order.getOwnerId() + "</td>");
            out.println("</tr>");

            out.println("<tr>");
            out.println("<th>상품명</th>");
            out.println("<td>" + order.getProductName() + "</td>");
            out.println("</tr>");

            out.println("<tr>");
            out.println("<th>가격</th>");
            out.println("<td>" + order.getPrice() + "원</td>");
            out.println("</tr>");
            out.println("</table>");

            if (!loginUserId.equals(order.getOwnerId())) {
                out.println("<div class='attack-alert'>");
                out.println("공격 성공: 다른 사용자의 주문 정보가 노출되었습니다.");
                out.println("</div>");
            } else {
                out.println("<div class='normal-alert'>");
                out.println("정상 조회: 본인의 주문 정보입니다.");
                out.println("</div>");
            }
        }

        out.println("<div class='nav'>");
        out.println("<a href='" + request.getContextPath() + "/home.jsp'>홈으로</a>");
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
        out.println("<title>IDOR 방어 성공</title>");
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
        out.println("<div class='forbidden'>권한 없음: 다른 사용자의 주문 정보에는 접근할 수 없습니다.</div>");
        out.println("<p><strong>방어 성공:</strong> 로그인 사용자와 주문 소유자가 일치하지 않아 요청을 차단했습니다.</p>");
        out.println("<div class='nav'>");
        out.println("<a href='" + request.getContextPath() + "/home.jsp'>홈으로</a>");
        out.println("</div>");
        out.println("</div>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}
