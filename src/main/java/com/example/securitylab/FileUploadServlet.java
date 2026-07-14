package com.example.securitylab;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.nio.file.Paths;
import java.util.UUID;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;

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
            response.sendRedirect(request.getContextPath() + "/upload");
            return;
        }

        String submittedFileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();

        /*
         * [시큐어코딩 적용 위치]
         *
         * 아래 검증 코드를 추가하면 이미지가 아닌 파일 업로드를 차단할 수 있다.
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
         * [취약 코드 위치]
         *
         * 문제점:
         * 1. 확장자 allowlist 검증 없음
         * 2. MIME 타입 검증 없음
         * 3. 파일 시그니처 검증 없음
         * 4. 사용자가 올린 파일명을 그대로 사용
         * 5. 웹에서 직접 접근 가능한 /uploads 경로에 저장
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
        out.println("<title>프로필 이미지 업로드 결과</title>");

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

        out.println("<div class='badge'>현재 로그인 사용자: " + userId + "</div>");

        out.println("<h1>업로드 완료</h1>");

        out.println("<h2 class='section-title'>업로드 파일 정보</h2>");
        out.println("<table class='info-table'>");
        out.println("<tr><th>파일명</th><td>" + submittedFileName + "</td></tr>");
        out.println("<tr><th>저장 경로</th><td>/uploads/" + submittedFileName + "</td></tr>");
        out.println(
                "<tr><th>직접 접근 URL</th><td><a href='" + fileUrl + "' target='_blank'>" + fileUrl + "</a></td></tr>");
        out.println("</table>");

        out.println("<div class='preview-area'>");

        if (imageExtension) {
            out.println("<h2 class='section-title'>프로필 이미지 미리보기</h2>");
            out.println("<img class='preview-img' src='" + fileUrl + "' alt='uploaded profile image'>");
        } else {
            out.println("<h2 class='section-title'>업로드된 파일 확인</h2>");
            out.println("<p>이 파일은 이미지 확장자가 아니지만 업로드가 허용되었습니다.</p>");
            out.println("<p><a href='" + fileUrl + "' target='_blank'>업로드된 파일 직접 열기</a></p>");
        }

        out.println("</div>");

        if (imageExtension) {
            out.println("<div class='normal-alert'>정상 업로드: 이미지 파일이 업로드되었습니다.</div>");
        } else {
            out.println("<div class='attack-alert'>공격 성공: 이미지가 아닌 파일이 업로드되고 웹에서 직접 접근 가능합니다.</div>");
        }

        out.println("<div class='nav'>");
        out.println("<a href='" + request.getContextPath() + "/upload'>프로필 이미지 변경으로</a>");
        out.println("<a class='secondary' href='" + request.getContextPath() + "/home.jsp'>홈으로</a>");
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
        out.println("<title>파일 업로드 차단</title>");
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
        out.println("<div class='forbidden'>허용되지 않는 파일 형식입니다.</div>");
        out.println("<p><strong>방어 성공:</strong> 이미지 파일이 아닌 업로드 요청을 차단했습니다.</p>");
        out.println("<p>업로드 시도 파일명: " + fileName + "</p>");
        out.println("<div class='nav'>");
        out.println("<a href='" + request.getContextPath() + "/upload'>프로필 이미지 변경으로</a>");
        out.println("</div>");
        out.println("</div>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}
