package com.example.securitylab;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class SsrfPreviewServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.sendRedirect(request.getContextPath() + "/ssrf");
    }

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

        String targetUrl = request.getParameter("url");

        if (targetUrl == null || targetUrl.trim().isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "URL 값이 필요합니다.");
            return;
        }

        /*
         * [시큐어코딩 적용 위치]
         *
         * 아래 URL 검증 코드를 추가하면 SSRF 공격을 차단할 수 있다.
         *
         * if (!isAllowedUrl(targetUrl)) {
         * showForbiddenPage(request, response, targetUrl);
         * return;
         * }
         */

        /*
         * [취약 코드 위치]
         *
         * 문제점:
         * 사용자가 입력한 URL을 검증하지 않고 서버가 직접 요청한다.
         *
         * 정상 URL:
         * http://localhost:8080/security-lab/public/news
         *
         * 공격 URL:
         * http://internal-admin/admin-status.html
         */
        FetchResult result = fetchUrl(targetUrl);

        boolean isInternalLeak = result.body.contains("INTERNAL-BACKUP-2026")
                || result.body.contains("FAKE_DB_PASSWORD_FOR_LAB")
                || targetUrl.contains("internal-admin");

        PreviewData preview = parsePreviewData(result.body);

        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='ko'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>LinkShare - 링크 미리보기</title>");
        out.println("<style>");

        out.println(
                "body { margin: 0; font-family: Arial, 'Malgun Gothic', sans-serif; background: #f4f6f8; color: #222; }");
        out.println(
                ".top-bar { background: #0b78b6; color: white; padding: 22px 40px; font-size: 26px; font-weight: bold; }");
        out.println(".container { max-width: 1100px; margin: 40px auto; padding: 0 20px; }");
        out.println(
                ".card { background: white; border-radius: 14px; box-shadow: 0 4px 14px rgba(0,0,0,0.08); padding: 34px; }");
        out.println(
                ".section-title { font-size: 24px; margin: 24px 0 16px 0; border-left: 6px solid #0b78b6; padding-left: 12px; }");
        out.println(
                ".url-box { background: #f8fafc; border: 1px solid #e1e7ec; border-radius: 10px; padding: 14px 16px; word-break: break-all; font-family: Consolas, monospace; color: #0b5f8f; }");

        out.println(
                ".preview-card { display: flex; gap: 20px; background: #ffffff; border: 1px solid #d9e2ec; border-radius: 14px; overflow: hidden; margin-top: 16px; }");
        out.println(
                ".preview-image { width: 210px; min-height: 180px; display: flex; align-items: center; justify-content: center; font-size: 48px; font-weight: bold; color: white; background: #0b78b6; }");
        out.println(".preview-body { padding: 24px; flex: 1; }");
        out.println(
                ".preview-label { display: inline-block; padding: 6px 10px; border-radius: 20px; background: #eef6fb; color: #0b5f8f; font-weight: bold; font-size: 13px; margin-bottom: 12px; }");
        out.println(".preview-title { font-size: 26px; font-weight: bold; margin-bottom: 12px; }");
        out.println(".preview-desc { color: #555; line-height: 1.6; margin-bottom: 16px; }");
        out.println(
                ".preview-url { font-family: Consolas, monospace; color: #666; font-size: 14px; word-break: break-all; }");

        out.println(
                ".leak-warning { margin-top: 24px; padding: 18px 20px; border-radius: 10px; background: #fff1f0; border: 1px solid #ffccc7; color: #cf1322; font-size: 18px; font-weight: bold; }");
        out.println(
                ".normal-alert { margin-top: 24px; padding: 18px 20px; border-radius: 10px; background: #f6ffed; border: 1px solid #b7eb8f; color: #237804; font-size: 18px; font-weight: bold; }");

        out.println(
                ".leaked-frame-wrap { margin-top: 18px; border: 2px solid #cf1322; border-radius: 12px; overflow: hidden; background: #111827; }");
        out.println(
                ".leaked-frame-header { background: #cf1322; color: white; padding: 12px 16px; font-weight: bold; }");
        out.println(".leaked-frame { width: 100%; height: 720px; border: none; background: white; display: block; }");

        out.println(".nav { margin-top: 28px; padding-top: 22px; border-top: 1px solid #e5e8eb; }");
        out.println(
                ".nav a { display: inline-block; padding: 10px 16px; border-radius: 8px; background: #0b78b6; color: white; text-decoration: none; font-weight: bold; margin-right: 8px; }");
        out.println(".nav a.secondary { background: #6c757d; }");
        out.println(
                "@media (max-width: 750px) { .preview-card { flex-direction: column; } .preview-image { width: 100%; min-height: 120px; } .leaked-frame { height: 620px; } }");

        out.println("</style>");
        out.println("</head>");
        out.println("<body>");

        out.println("<div class='top-bar'>LinkShare - 링크 미리보기</div>");

        out.println("<div class='container'>");
        out.println("<div class='card'>");

        out.println("<h2 class='section-title'>요청 URL</h2>");
        out.println("<div class='url-box'>" + escapeHtml(targetUrl) + "</div>");

        if (isInternalLeak) {
            out.println("<h2 class='section-title'>서버가 가져온 내부 응답</h2>");
            out.println("<div class='leaked-frame-wrap'>");
            out.println("<div class='leaked-frame-header'>INTERNAL RESPONSE RENDERED BY WEB-APP SERVER</div>");
            out.println("<iframe class='leaked-frame' srcdoc=\"" + escapeHtmlAttribute(result.body) + "\"></iframe>");
            out.println("</div>");

            out.println("<div class='leak-warning'>");
            out.println("공격 성공: 브라우저로 직접 접근할 수 없는 내부 관리자 대시보드가 서버를 통해 노출되었습니다.");
            out.println("</div>");
        } else {
            out.println("<h2 class='section-title'>웹페이지 미리보기</h2>");

            out.println("<div class='preview-card'>");
            out.println("<div class='preview-image'>NEWS</div>");
            out.println("<div class='preview-body'>");
            out.println("<div class='preview-label'>공개 페이지</div>");
            out.println("<div class='preview-title'>" + escapeHtml(preview.title) + "</div>");
            out.println("<div class='preview-desc'>" + escapeHtml(preview.description) + "</div>");
            out.println("<div class='preview-url'>" + escapeHtml(targetUrl) + "</div>");
            out.println("</div>");
            out.println("</div>");

            out.println("<div class='normal-alert'>");
            out.println("정상 미리보기: 공개 페이지의 제목과 설명이 미리보기 카드로 출력되었습니다.");
            out.println("</div>");
        }

        out.println("<div class='nav'>");
        out.println("<a href='" + request.getContextPath() + "/ssrf/lab'>게시글 작성으로</a>");
        out.println("<a class='secondary' href='" + request.getContextPath() + "/home.jsp'>홈으로</a>");
        out.println("</div>");

        out.println("</div>");
        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }

    private FetchResult fetchUrl(String targetUrl) throws IOException {
        URL url = new URL(targetUrl);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();

        connection.setRequestMethod("GET");
        connection.setConnectTimeout(3000);
        connection.setReadTimeout(3000);

        int statusCode = connection.getResponseCode();

        InputStream stream;

        if (statusCode >= 400) {
            stream = connection.getErrorStream();
        } else {
            stream = connection.getInputStream();
        }

        String body = readStream(stream);

        connection.disconnect();

        return new FetchResult(statusCode, body);
    }

    /*
     * [방어용 보조 메서드]
     *
     * 현재는 호출되지 않는다.
     * 시큐어코딩 적용 단계에서 doPost() 상단의 주석 처리된 if문을 활성화하면 사용된다.
     */
    private boolean isAllowedUrl(String targetUrl) {
        return "http://localhost:8080/security-lab/public/news".equals(targetUrl)
                || "http://localhost:8080/security-lab/ssrf/public-news".equals(targetUrl);
    }

    private void showForbiddenPage(HttpServletRequest request, HttpServletResponse response, String targetUrl)
            throws IOException {

        response.setStatus(HttpServletResponse.SC_FORBIDDEN);

        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='ko'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>SSRF 방어 성공</title>");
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
        out.println(
                ".url-box { margin-top: 16px; background: #f8fafc; border: 1px solid #e1e7ec; border-radius: 10px; padding: 16px 18px; word-break: break-all; }");
        out.println(".nav { margin-top: 28px; }");
        out.println(
                ".nav a { display: inline-block; padding: 10px 16px; border-radius: 8px; background: #0b78b6; color: white; text-decoration: none; font-weight: bold; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");

        out.println("<div class='top-bar'>403 Forbidden</div>");
        out.println("<div class='container'>");
        out.println("<div class='card'>");

        out.println("<div class='forbidden'>허용되지 않은 URL입니다.</div>");
        out.println("<p><strong>방어 성공:</strong> allowlist에 등록되지 않은 내부 URL 요청을 차단했습니다.</p>");
        out.println("<div class='url-box'>" + escapeHtml(targetUrl) + "</div>");

        out.println("<div class='nav'>");
        out.println("<a href='" + request.getContextPath() + "/ssrf/lab'>게시글 작성으로</a>");
        out.println("</div>");

        out.println("</div>");
        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }

    private PreviewData parsePreviewData(String html) {
        String title = extractFirstMatch(html, "<title>(.*?)</title>");
        String description = extractFirstMatch(html,
                "<meta\\s+name=['\"]description['\"]\\s+content=['\"](.*?)['\"]\\s*/?>");
        String heading = extractFirstMatch(html, "<h1[^>]*>(.*?)</h1>");

        if (title.isEmpty()) {
            title = heading;
        }

        if (description.isEmpty()) {
            description = heading;
        }

        if (title.isEmpty()) {
            title = "제목 없음";
        }

        if (description.isEmpty()) {
            description = "설명 정보를 찾을 수 없습니다.";
        }

        return new PreviewData(title, description);
    }

    private String extractFirstMatch(String text, String regex) {
        if (text == null) {
            return "";
        }

        Pattern pattern = Pattern.compile(regex, Pattern.CASE_INSENSITIVE | Pattern.DOTALL);
        Matcher matcher = pattern.matcher(text);

        if (matcher.find()) {
            return stripHtml(matcher.group(1)).trim();
        }

        return "";
    }

    private String stripHtml(String text) {
        if (text == null) {
            return "";
        }

        return text.replaceAll("<[^>]*>", "").trim();
    }

    private String readStream(InputStream stream) throws IOException {
        if (stream == null) {
            return "";
        }

        StringBuilder sb = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(stream, "UTF-8"))) {
            String line;

            while ((line = reader.readLine()) != null) {
                sb.append(line).append("\n");
            }
        }

        return sb.toString();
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

    private String escapeHtmlAttribute(String text) {
        if (text == null) {
            return "";
        }

        return text.replace("&", "&amp;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;")
                .replace("<", "&lt;")
                .replace(">", "&gt;");
    }

    private static class FetchResult {
        private int statusCode;
        private String body;

        private FetchResult(int statusCode, String body) {
            this.statusCode = statusCode;
            this.body = body;
        }
    }

    private static class PreviewData {
        private String title;
        private String description;

        private PreviewData(String title, String description) {
            this.title = title;
            this.description = description;
        }
    }
}
