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
<title>Авторы &middot; Aurora Blogs</title>
</head>
<body>

<jsp:include page="/views/header.jsp" />

    <section class="page-head">
        <h2>Авторы журнала</h2>
        <div class="head-meta">
            каталог постоянных авторов <strong>${authors.size()}</strong>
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
                    <h3>Реестр авторов</h3>
                    <span class="count">записей: ${authors.size()}</span>
                </div>
                <div class="card-body no-pad table-responsive">
                    <table class="table app-table align-middle mb-0">
                        <thead>
                            <tr>
                                <th style="width: 70px;">№</th>
                                <th>Автор</th>
                                <th style="width: 140px;">Зарегистрирован</th>
                                <th>E-mail</th>
                                <th class="text-end" style="width: 110px;">Действия</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="author" items="${authors}">
                                <tr>
                                    <td><span class="id-num">${author.id}</span></td>
                                    <td>
                                        <span class="avatar-circle">${fn:substring(author.name,0,1)}</span>
                                        <span class="author-name">${author.name}</span>
                                    </td>
                                    <td><span class="date-cell">${author.registrationDate}</span></td>
                                    <td><a class="email-cell" href="mailto:${author.email}">${author.email}</a></td>
                                    <td class="text-end">
                                        <a href="${pageContext.request.contextPath}/author?action=edit&id=${author.id}"
                                           class="act-btn" title="Редактировать">
                                            <i class="bi bi-pencil"></i>
                                        </a>
                                        <a href="${pageContext.request.contextPath}/author?action=delete&id=${author.id}"
                                           class="act-btn danger" title="Удалить"
                                           onclick="return confirm('Удалить автора «${author.name}» (id=${author.id})?');">
                                            <i class="bi bi-x-lg"></i>
                                        </a>
                                    </td>
                                </tr>
                            </c:forEach>
                            <c:if test="${empty authors}">
                                <tr><td colspan="5">
                                    <div class="empty-state">
                                        <i class="bi bi-archive"></i>
                                        Список авторов пуст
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
                            <c:when test="${not empty editAuthor}">
                                Правка записи
                            </c:when>
                            <c:otherwise>
                                Новый автор
                            </c:otherwise>
                        </c:choose>
                    </h3>
                </div>
                <div class="card-body">
                    <form method="POST" action="${pageContext.request.contextPath}/author">
                        <c:if test="${not empty editAuthor}">
                            <input type="hidden" name="id" value="${editAuthor.id}">
                            <div class="mb-3">
                                <label class="form-label">Идентификатор</label>
                                <input type="text" class="form-control" value="${editAuthor.id}" disabled>
                            </div>
                        </c:if>
                        <div class="mb-3">
                            <label for="name" class="form-label">Псевдоним</label>
                            <input type="text" name="name" id="name" class="form-control" required
                                   placeholder="напр., Артём Левин"
                                   value="${not empty editAuthor ? editAuthor.name : ''}">
                        </div>
                        <div class="mb-3">
                            <label for="registrationDate" class="form-label">Дата регистрации</label>
                            <input type="date" name="registrationDate" id="registrationDate"
                                   class="form-control" required
                                   value="${not empty editAuthor ? editAuthor.registrationDate : ''}">
                        </div>
                        <div class="mb-3">
                            <label for="email" class="form-label">Контактный e-mail</label>
                            <input type="email" name="email" id="email" class="form-control" required
                                   placeholder="user@aurora.blog"
                                   value="${not empty editAuthor ? editAuthor.email : ''}">
                        </div>
                        <div class="d-grid gap-2">
                            <button type="submit" class="btn-publish">
                                <c:choose>
                                    <c:when test="${not empty editAuthor}">
                                        <i class="bi bi-check2"></i> Сохранить правки
                                    </c:when>
                                    <c:otherwise>
                                        <i class="bi bi-plus"></i> Зарегистрировать
                                    </c:otherwise>
                                </c:choose>
                            </button>
                            <c:if test="${not empty editAuthor}">
                                <a href="${pageContext.request.contextPath}/author" class="btn-cancel">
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
