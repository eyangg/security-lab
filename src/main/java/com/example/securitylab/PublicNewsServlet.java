package com.example.securitylab;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class PublicNewsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html; charset=UTF-8");

        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='ko'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");

        // 미리보기 카드에서 읽히는 제목
        out.println("<title>오픈AI 보안 연구, 기업용 생성형 AI 서비스 안정성 강화에 주목</title>");

        // 미리보기 카드에서 읽히는 설명
        out.println(
                "<meta name='description' content='국내외 기업들이 생성형 AI 서비스 확산에 따라 보안 위협 대응과 안전한 서비스 운영 체계 구축에 속도를 내고 있다.'>");

        out.println("<style>");
        out.println("body {");
        out.println("    margin: 0;");
        out.println("    font-family: Arial, 'Malgun Gothic', sans-serif;");
        out.println("    background: #f5f6f7;");
        out.println("    color: #222;");
        out.println("}");
        out.println(".top-header {");
        out.println("    background: white;");
        out.println("    border-bottom: 1px solid #e5e8eb;");
        out.println("}");
        out.println(".top-header-inner {");
        out.println("    max-width: 1000px;");
        out.println("    margin: 0 auto;");
        out.println("    padding: 18px 20px;");
        out.println("    display: flex;");
        out.println("    align-items: center;");
        out.println("    justify-content: space-between;");
        out.println("}");
        out.println(".logo {");
        out.println("    font-size: 28px;");
        out.println("    font-weight: 800;");
        out.println("    color: #0b78b6;");
        out.println("    letter-spacing: -0.5px;");
        out.println("}");
        out.println(".menu {");
        out.println("    color: #666;");
        out.println("    font-size: 14px;");
        out.println("}");
        out.println(".menu span {");
        out.println("    margin-left: 18px;");
        out.println("}");
        out.println(".container {");
        out.println("    max-width: 860px;");
        out.println("    margin: 32px auto;");
        out.println("    padding: 0 20px 40px 20px;");
        out.println("}");
        out.println(".article-card {");
        out.println("    background: white;");
        out.println("    border-radius: 12px;");
        out.println("    box-shadow: 0 3px 12px rgba(0,0,0,0.06);");
        out.println("    padding: 34px 36px;");
        out.println("}");
        out.println(".category {");
        out.println("    display: inline-block;");
        out.println("    color: #0b78b6;");
        out.println("    font-weight: bold;");
        out.println("    font-size: 14px;");
        out.println("    margin-bottom: 14px;");
        out.println("}");
        out.println(".title {");
        out.println("    margin: 0;");
        out.println("    font-size: 34px;");
        out.println("    line-height: 1.35;");
        out.println("    letter-spacing: -0.4px;");
        out.println("}");
        out.println(".summary {");
        out.println("    margin-top: 18px;");
        out.println("    font-size: 18px;");
        out.println("    line-height: 1.7;");
        out.println("    color: #444;");
        out.println("    padding-bottom: 20px;");
        out.println("    border-bottom: 1px solid #eceff2;");
        out.println("}");
        out.println(".meta {");
        out.println("    margin-top: 18px;");
        out.println("    color: #666;");
        out.println("    font-size: 14px;");
        out.println("    line-height: 1.7;");
        out.println("}");
        out.println(".reporter {");
        out.println("    font-weight: bold;");
        out.println("    color: #222;");
        out.println("}");
        out.println(".hero-image {");
        out.println("    margin: 28px 0 14px 0;");
        out.println("    height: 360px;");
        out.println("    border-radius: 12px;");
        out.println("    background: linear-gradient(135deg, #dbeafe 0%, #eef6fb 45%, #d9f0ff 100%);");
        out.println("    border: 1px solid #d7e5ef;");
        out.println("    display: flex;");
        out.println("    align-items: center;");
        out.println("    justify-content: center;");
        out.println("    flex-direction: column;");
        out.println("    text-align: center;");
        out.println("    color: #0b5f8f;");
        out.println("}");
        out.println(".hero-image .hero-main {");
        out.println("    font-size: 44px;");
        out.println("    font-weight: 800;");
        out.println("    margin-bottom: 10px;");
        out.println("}");
        out.println(".hero-image .hero-sub {");
        out.println("    font-size: 18px;");
        out.println("    color: #356b8d;");
        out.println("}");
        out.println(".caption {");
        out.println("    font-size: 13px;");
        out.println("    color: #777;");
        out.println("    margin-bottom: 26px;");
        out.println("}");
        out.println(".article-body {");
        out.println("    font-size: 17px;");
        out.println("    line-height: 1.95;");
        out.println("    color: #222;");
        out.println("}");
        out.println(".article-body p {");
        out.println("    margin: 0 0 22px 0;");
        out.println("}");
        out.println(".highlight-box {");
        out.println("    margin: 26px 0;");
        out.println("    padding: 20px 22px;");
        out.println("    background: #f8fafc;");
        out.println("    border-left: 5px solid #0b78b6;");
        out.println("    border-radius: 8px;");
        out.println("    color: #333;");
        out.println("}");
        out.println(".footer-note {");
        out.println("    margin-top: 28px;");
        out.println("    padding-top: 18px;");
        out.println("    border-top: 1px solid #eceff2;");
        out.println("    color: #666;");
        out.println("    font-size: 13px;");
        out.println("}");
        out.println("@media (max-width: 700px) {");
        out.println("    .title { font-size: 28px; }");
        out.println("    .summary { font-size: 16px; }");
        out.println("    .article-card { padding: 24px 20px; }");
        out.println("    .hero-image { height: 240px; }");
        out.println("    .hero-image .hero-main { font-size: 34px; }");
        out.println("}");
        out.println("</style>");

        out.println("</head>");
        out.println("<body>");

        out.println("<div class='top-header'>");
        out.println("    <div class='top-header-inner'>");
        out.println("        <div class='logo'>OpenTech Daily</div>");
        out.println("        <div class='menu'>");
        out.println("            <span>정치</span>");
        out.println("            <span>경제</span>");
        out.println("            <span>IT/과학</span>");
        out.println("            <span>국제</span>");
        out.println("        </div>");
        out.println("    </div>");
        out.println("</div>");

        out.println("<div class='container'>");
        out.println("    <div class='article-card'>");

        out.println("        <div class='category'>IT/과학</div>");
        out.println("        <h1 class='title'>오픈AI 보안 연구, 기업용 생성형 AI 서비스 안정성 강화에 주목</h1>");

        out.println("        <div class='summary'>");
        out.println(
                "            국내외 기업들이 생성형 AI 기술을 다양한 업무에 도입하면서, 서비스 품질뿐 아니라 보안 위협 대응과 안전한 운영 체계 구축의 중요성이 빠르게 커지고 있다.");
        out.println("        </div>");

        out.println("        <div class='meta'>");
        out.println("            <span class='reporter'>김민지 기자</span> | 입력 2026.07.02 10:40 | 수정 2026.07.02 11:15");
        out.println("        </div>");

        out.println("        <div class='hero-image'>");
        out.println("            <div class='hero-main'>AI SECURITY</div>");
        out.println("            <div class='hero-sub'>생성형 AI 서비스 안정성·보안 대응 이슈 부상</div>");
        out.println("        </div>");
        out.println("        <div class='caption'>기업들이 생성형 AI 서비스를 도입하는 과정에서 보안 검증과 운영 안정성 확보가 핵심 과제로 떠오르고 있다.</div>");

        out.println("        <div class='article-body'>");
        out.println(
                "            <p>생성형 AI 기반 서비스가 고객 상담, 문서 자동화, 검색 보조, 업무 지원 등 다양한 영역으로 빠르게 확산되면서 기업들은 기능 경쟁과 함께 안전한 서비스 운영 체계 마련에 집중하고 있다.</p>");

        out.println(
                "            <p>특히 프롬프트 기반 서비스는 기존 웹 서비스와 달리 입력 데이터의 형태가 자유롭고, 외부 콘텐츠와 연결되는 경우가 많아 기존 보안 정책만으로는 충분하지 않다는 지적이 나온다. 이 때문에 서비스 사업자들은 악성 입력 탐지, 민감정보 노출 방지, 내부 시스템 접근 통제와 같은 보안 통제를 강화하는 추세다.</p>");

        out.println("            <div class='highlight-box'>");
        out.println("                업계 관계자는 “생성형 AI 서비스는 편의성과 혁신성만큼이나, 안전한 운영 구조와 보안 대응 체계를 함께 설계하는 것이 중요하다”고 말했다.");
        out.println("            </div>");

        out.println(
                "            <p>전문가들은 특히 외부 입력을 처리하는 기능에서 서버가 내부 자원에 접근할 수 있는 경우, 예상치 못한 취약점으로 이어질 수 있다고 설명한다. 이에 따라 링크 미리보기, 파일 처리, API 연동과 같은 기능에서는 입력값 검증과 접근 제어가 필수적이라고 조언한다.</p>");

        out.println("            <p>한편 기업들은 서비스 도입 초기부터 개발 단계 보안 점검과 운영 단계 모니터링을 함께 적용해 안정성을 높이려는 움직임을 보이고 있다.</p>");
        out.println("        </div>");

        out.println("        <div class='footer-note'>");
        out.println("            ※ 본 페이지는 링크 미리보기 실습용 공개 페이지입니다.");
        out.println("        </div>");

        out.println("    </div>");
        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }
}
