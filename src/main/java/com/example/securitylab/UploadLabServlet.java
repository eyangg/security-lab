package com.example.securitylab;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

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
        out.println("<title>프로필 이미지 변경</title>");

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

        out.println("<div class='badge'>현재 로그인 사용자: " + userId + "</div>");

        out.println("<h1 class='title'>프로필 이미지 변경</h1>");
        out.println("<p class='subtitle'>사용자 프로필에 표시할 이미지를 업로드합니다. 일반 서비스에서는 jpg, png 같은 이미지 파일만 허용되어야 합니다.</p>");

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
        out.println("프로필 이미지 상태: " + (profileImageUrl == null ? "기본 이미지 사용 중" : "사용자 업로드 이미지 적용됨"));
        out.println("</div>");
        out.println("</div>");

        out.println("<h2 class='section-title'>이미지 업로드</h2>");
        out.println("<div class='upload-panel'>");
        out.println("<form action='" + request.getContextPath()
                + "/upload/vuln' method='post' enctype='multipart/form-data'>");
        out.println("<input type='file' name='file'>");
        out.println("<div class='hint'>권장 형식: jpg, jpeg, png, gif</div>");

        out.println("<div class='button-row'>");
        out.println("<a class='btn btn-secondary' href='" + request.getContextPath() + "/home.jsp'>홈으로</a>");
        out.println("<button class='btn' type='submit'>프로필 이미지 업로드</button>");
        out.println("</div>");

        out.println("</form>");
        out.println("</div>");

        out.println("</div>");
        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }
}
