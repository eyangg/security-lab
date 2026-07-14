package com.example.securitylab;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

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
        out.println("<title>LinkShare - 새 게시글 작성</title>");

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

        out.println("<div class='user'>작성자: " + userId + "</div>");

        out.println("<h1 class='title'>새 게시글 작성</h1>");
        out.println("<p class='subtitle'>공유하고 싶은 링크를 첨부하면, 링크의 제목과 설명을 미리보기 카드로 생성합니다.</p>");

        out.println("<form action='" + request.getContextPath() + "/ssrf/preview' method='post'>");

        out.println("<div class='form-group'>");
        out.println("<label for='postTitle'>게시글 제목</label>");
        out.println("<input type='text' id='postTitle' name='postTitle' value='오늘 공유할 링크'>");
        out.println("</div>");

        out.println("<div class='form-group'>");
        out.println("<label for='postContent'>게시글 내용</label>");
        out.println("<textarea id='postContent' name='postContent'>관심 있는 페이지를 공유합니다. 아래 링크 미리보기를 확인해 주세요.</textarea>");
        out.println("</div>");

        out.println("<div class='link-panel'>");
        out.println("<div class='link-title'>링크 첨부</div>");
        out.println("<div class='link-desc'>뉴스, 블로그, 문서 URL을 입력하면 서버가 페이지 정보를 가져와 미리보기 카드를 생성합니다.</div>");

        out.println("<div class='form-group'>");
        out.println("<label for='url'>URL</label>");
        out.println("<input type='text' id='url' name='url' value='http://localhost:8080/security-lab/ssrf/public-news'>");
        out.println("</div>");

        out.println("</div>");

        out.println("<div class='button-row'>");
        out.println("<a class='btn btn-secondary' href='" + request.getContextPath() + "/home.jsp'>홈으로</a>");
        out.println("<button class='btn' type='submit'>링크 미리보기 생성</button>");
        out.println("</div>");

        out.println("</form>");

        out.println("</div>");
        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }
}
