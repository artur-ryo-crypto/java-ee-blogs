<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c"  uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<!DOCTYPE html>
<html lang="ru">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap-icons.min.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
<title>Статьи &middot; Aurora Blogs</title>
</head>
<body>

<jsp:include page="/views/header.jsp" />

    <section class="page-head">
        <h2>Лента статей</h2>
        <div class="head-meta">
            публикации авторов журнала <strong>${blogs.size()}</strong>
        </div>
    </section>

    <c:if test="${not empty error}">
        <div class="alert-paper">
            <i class="bi bi-exclamation-circle"></i>
            <div>${error}</div>
        </div>
    </c:if>

    <div class="row-flex">
        <div class="col-list">
            <div class="paper-card">
                <div class="card-head">
                    <h3>Реестр публикаций</h3>
                    <span class="count">записей: ${blogs.size()}</span>
                </div>
                <div class="card-body no-pad table-responsive">
                    <table class="table app-table align-middle mb-0">
                        <thead>
                            <tr>
                                <th style="width: 60px;">№</th>
                                <th>Заголовок &amp; превью</th>
                                <th style="width: 150px;">Автор</th>
                                <th style="width: 110px;">Опубликовано</th>
                                <th class="text-end" style="width: 100px;">Действия</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="blog" items="${blogs}">
                                <tr>
                                    <td><span class="id-num">${blog.id}</span></td>
                                    <td>
                                        <div class="title-name">${blog.title}</div>
                                        <span class="snippet">${blog.shortContent}</span>
                                    </td>
                                    <td><span class="tag-pill">${blog.author}</span></td>
                                    <td><span class="date-cell">${blog.creationDate}</span></td>
                                    <td class="text-end">
                                        <a href="${pageContext.request.contextPath}/blog?action=edit&id=${blog.id}"
                                           class="act-btn" title="Редактировать">
                                            <i class="bi bi-pencil"></i>
                                        </a>
                                        <a href="${pageContext.request.contextPath}/blog?action=delete&id=${blog.id}"
                                           class="act-btn danger" title="Удалить"
                                           onclick="return confirm('Удалить статью «${blog.title}» (id=${blog.id})?');">
                                            <i class="bi bi-x-lg"></i>
                                        </a>
                                    </td>
                                </tr>
                            </c:forEach>
                            <c:if test="${empty blogs}">
                                <tr><td colspan="5">
                                    <div class="empty-state">
                                        <i class="bi bi-journal-x"></i>
                                        Опубликованных статей пока нет
                                    </div>
                                </td></tr>
                            </c:if>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>

        <div class="col-form">
            <div class="paper-card">
                <div class="card-head">
                    <h3>
                        <c:choose>
                            <c:when test="${not empty editBlog}">
                                Правка статьи
                            </c:when>
                            <c:otherwise>
                                Новая публикация
                            </c:otherwise>
                        </c:choose>
                    </h3>
                </div>
                <div class="card-body">
                    <form method="POST" action="${pageContext.request.contextPath}/blog">
                        <c:if test="${not empty editBlog}">
                            <input type="hidden" name="id" value="${editBlog.id}">
                            <div class="mb-3">
                                <label class="form-label">Идентификатор</label>
                                <input type="text" class="form-control" value="${editBlog.id}" disabled>
                            </div>
                        </c:if>
                        <div class="mb-3">
                            <label for="title" class="form-label">Заголовок</label>
                            <input type="text" name="title" id="title" class="form-control" required
                                   maxlength="200" placeholder="напр., Java EE 9 vs Spring Boot"
                                   value="${not empty editBlog ? editBlog.title : ''}">
                        </div>
                        <div class="mb-3">
                            <label for="idAuthor" class="form-label">Автор</label>
                            <select name="idAuthor" id="idAuthor" class="form-select" required>
                                <option value="">&mdash; выберите автора &mdash;</option>
                                <c:forEach var="a" items="${authors}">
                                    <option value="${a.id}"
                                        <c:if test="${not empty editBlog and editBlog.idAuthor == a.id}">selected</c:if>>
                                        ${a.name}
                                    </option>
                                </c:forEach>
                            </select>
                        </div>
                        <div class="mb-3">
                            <label for="creationDate" class="form-label">Дата публикации</label>
                            <input type="date" name="creationDate" id="creationDate" class="form-control" required
                                   value="${not empty editBlog ? editBlog.creationDate : ''}">
                        </div>
                        <div class="mb-3">
                            <label for="content" class="form-label">Текст статьи</label>
                            <textarea name="content" id="content" class="form-control" required rows="5"
                                      placeholder="Тело статьи&hellip;">${not empty editBlog ? editBlog.content : ''}</textarea>
                        </div>
                        <div class="d-grid gap-2">
                            <button type="submit" class="btn-publish">
                                <c:choose>
                                    <c:when test="${not empty editBlog}">
                                        <i class="bi bi-check2"></i> Сохранить правки
                                    </c:when>
                                    <c:otherwise>
                                        <i class="bi bi-send"></i> Опубликовать
                                    </c:otherwise>
                                </c:choose>
                            </button>
                            <c:if test="${not empty editBlog}">
                                <a href="${pageContext.request.contextPath}/blog" class="btn-cancel">
                                    Отменить
                                </a>
                            </c:if>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>

<jsp:include page="/views/footer.jsp" />

<script src="${pageContext.request.contextPath}/js/jquery-3.6.4.js"></script>
<script defer src="${pageContext.request.contextPath}/js/bootstrap.bundle.min.js"></script>

</body>
</html>
