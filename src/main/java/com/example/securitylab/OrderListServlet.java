package com.example.securitylab;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class OrderListServlet extends HttpServlet {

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

        String userId = (String) session.getAttribute("userId");
        List<Order> orders = OrderRepository.findByOwnerId(userId);

        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='ko'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>IDOR 실습 - 주문 목록</title>");
        out.println("<style>");
        out.println("body { margin: 0; font-family: Arial, 'Malgun Gothic', sans-serif; background: #f4f6f8; color: #222; }");
        out.println(".top-bar { background: #0b78b6; color: white; padding: 22px 40px; font-size: 26px; font-weight: bold; }");
        out.println(".container { max-width: 980px; margin: 40px auto; padding: 0 20px; }");
        out.println(".card { background: white; border-radius: 12px; box-shadow: 0 4px 14px rgba(0,0,0,0.08); padding: 32px; }");
        out.println(".badge { display: inline-block; background: #eef6fb; color: #0b5f8f; padding: 8px 14px; border-radius: 20px; font-weight: bold; margin-bottom: 20px; }");
        out.println(".section-title { font-size: 24px; margin: 26px 0 16px; border-left: 6px solid #0b78b6; padding-left: 12px; }");
        out.println("table { width: 100%; border-collapse: collapse; margin-top: 12px; }");
        out.println("th { text-align: left; background: #f0f3f5; padding: 14px; border-bottom: 1px solid #ddd; }");
        out.println("td { padding: 14px; border-bottom: 1px solid #ddd; }");
        out.println(".btn { display: inline-block; padding: 9px 13px; border-radius: 8px; background: #0b78b6; color: white; text-decoration: none; font-weight: bold; margin-right: 8px; }");
        out.println(".btn-safe { background: #237804; }");
        out.println(".btn-danger { background: #cf1322; }");
        out.println(".guide { background: #f8fafc; border: 1px solid #e1e7ec; border-radius: 10px; padding: 18px 20px; line-height: 1.7; }");
        out.println(".nav { margin-top: 28px; padding-top: 22px; border-top: 1px solid #e5e8eb; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='top-bar'>IDOR 실습 - 주문 목록</div>");
        out.println("<div class='container'>");
        out.println("<div class='card'>");
        out.println("<div class='badge'>현재 로그인 사용자: " + escapeHtml(userId) + "</div>");

        out.println("<h2 class='section-title'>내 주문 목록</h2>");

        if (orders.isEmpty()) {
            out.println("<p>주문이 없습니다.</p>");
        } else {
            out.println("<table>");
            out.println("<tr><th>주문 ID</th><th>상품명</th><th>가격</th><th>상세 조회</th></tr>");

            for (Order order : orders) {
                out.println("<tr>");
                out.println("<td>" + order.getOrderId() + "</td>");
                out.println("<td>" + escapeHtml(order.getProductName()) + "</td>");
                out.println("<td>" + order.getPrice() + "원</td>");
                out.println("<td><a class='btn' href='" + request.getContextPath() + "/order?id="
                        + order.getOrderId() + "'>조회</a></td>");
                out.println("</tr>");
            }

            out.println("</table>");
        }

        out.println("<h2 class='section-title'>공격 재현</h2>");
        out.println("<div class='guide'>");
        out.println("<p>alice로 로그인한 뒤 URL의 주문 ID를 bob의 주문 ID인 <strong>1002</strong>로 바꾸면 현재 취약 코드 상태에서는 타인 주문이 노출됩니다.</p>");
        out.println("<p>방어 실습에서는 <strong>IdorOrderDetailServlet.java</strong>의 주석 처리된 소유자 검증 코드를 직접 추가한 뒤 재빌드합니다.</p>");
        out.println("<a class='btn btn-danger' href='" + request.getContextPath() + "/order?id=1002'>공격 URL 열기</a>");
        out.println("</div>");

        out.println("<div class='nav'>");
        out.println("<a class='btn' href='" + request.getContextPath() + "/home.jsp'>홈으로</a>");
        out.println("<a class='btn' href='" + request.getContextPath() + "/logout'>로그아웃</a>");
        out.println("</div>");
        out.println("</div>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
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
}
