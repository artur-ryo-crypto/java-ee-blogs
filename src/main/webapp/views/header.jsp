<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
    // После RequestDispatcher.forward() из сервлета getRequestURI() показывает
    // путь JSP-вью, а не исходный URL. Поэтому сначала берём оригинальный URI
    // из forward-атрибута, и только если его нет — fallback на текущий URI.
    String reqUri = (String) request.getAttribute("jakarta.servlet.forward.request_uri");
    if (reqUri == null) reqUri = request.getRequestURI();
    String ctx    = request.getContextPath();
    String afterCtx = reqUri.startsWith(ctx) ? reqUri.substring(ctx.length()) : reqUri;
    if (afterCtx.isEmpty()) afterCtx = "/";
    boolean isHome    = afterCtx.equals("/") || afterCtx.equals("/index.jsp");
    boolean isBlogs   = afterCtx.startsWith("/blog");
    boolean isAuthors = afterCtx.startsWith("/author");
%>
<div class="app-shell">
    <aside class="sidebar">
        <a href="${pageContext.request.contextPath}/" class="brand">
            <div class="logo-tag">Aurora &middot; Изд. 2026</div>
            <h1>Aurora<br>Blogs</h1>
            <div class="subtitle">журнал авторских колонок</div>
        </a>

        <nav>
            <div class="nav-section-title">Платформа</div>
            <a href="${pageContext.request.contextPath}/" <%= isHome ? "class=\"active\"" : "" %>>
                <i class="bi bi-bookmark-star"></i><span>Главная</span>
            </a>
            <a href="${pageContext.request.contextPath}/blog" <%= isBlogs ? "class=\"active\"" : "" %>>
                <i class="bi bi-file-earmark-text"></i><span>Статьи</span>
            </a>
            <a href="${pageContext.request.contextPath}/author" <%= isAuthors ? "class=\"active\"" : "" %>>
                <i class="bi bi-feather"></i><span>Авторы</span>
            </a>

            <div class="nav-section-title">Проект</div>
            <a href="#">
                <i class="bi bi-git"></i><span>Репозиторий</span>
            </a>
            <a href="#">
                <i class="bi bi-clipboard-data"></i><span>Документация</span>
            </a>
        </nav>

        <div class="footer-meta">
            Папоян А.&nbsp;А., ПИZ-331<br>
            РГЭУ (РИНХ), весна 2026<br>
            Jakarta EE 9 &middot; <a href="#">PG&nbsp;16</a>
        </div>
    </aside>

    <main class="content">
