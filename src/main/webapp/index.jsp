<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<link rel="stylesheet" href="css/bootstrap.min.css">
<link rel="stylesheet" href="css/bootstrap-icons.min.css">
<link rel="stylesheet" href="css/style.css">
<title>Aurora Blogs &middot; Журнал авторских колонок</title>
</head>
<body>

    <jsp:include page="/views/header.jsp" />

        <section class="hero">
            <div class="kicker">Variant 05 &middot; Authors + Blogs &middot; ЛР 1&ndash;7</div>
            <h2>Платформа для тех,<br>кто <em>пишет</em>.</h2>
            <p class="lede">
                Aurora Blogs &mdash; компактная редакционная система. Авторы
                регистрируются, ведут собственную колонку и публикуют статьи
                на технические и нетехнические темы. Связь <em>many-to-one</em>
                выстроена через внешний ключ <code>blogs.authorid</code>.
            </p>
        </section>

        <section class="stat-strip">
            <div class="stat">
                <div class="num">${blogCount != null ? blogCount : '24'}</div>
                <div class="label">Статей опубликовано</div>
            </div>
            <div class="stat">
                <div class="num">${authorCount != null ? authorCount : '10'}</div>
                <div class="label">Действующих авторов</div>
            </div>
            <div class="stat">
                <div class="num">2</div>
                <div class="label">Таблицы в БД</div>
            </div>
            <div class="stat">
                <div class="num">3</div>
                <div class="label">Индекса PostgreSQL</div>
            </div>
        </section>

        <h3 class="section-title">
            Разделы платформы
            <span class="more-link"><a href="blog">Все материалы &rarr;</a></span>
        </h3>

        <section class="feature-cards">
            <a href="blog" class="feature-card persons">
                <div class="card-num">№ 01 &middot; Контент</div>
                <h3>Статьи</h3>
                <p>
                    Лента блог-публикаций: заголовок, автор, дата выхода и
                    краткое содержание. Доступны просмотр, создание,
                    редактирование и удаление через PRG-форму.
                </p>
                <span class="arrow">Открыть раздел &rarr;</span>
            </a>

            <a href="author" class="feature-card roles">
                <div class="card-num">№ 02 &middot; Люди</div>
                <h3>Авторы</h3>
                <p>
                    Каталог авторов журнала: псевдоним, дата регистрации,
                    контактный e-mail. Связан со статьями через внешний ключ
                    <code>authorid</code>.
                </p>
                <span class="arrow">Открыть раздел &rarr;</span>
            </a>

            <a href="#" class="feature-card stats">
                <div class="card-num">№ 03 &middot; Исходный код</div>
                <h3>Репозиторий</h3>
                <p>
                    Открытый репозиторий проекта на GitHub. Ветки
                    <code>dev1</code>&hellip;<code>dev7</code> ведутся
                    отдельно по каждой лабораторной работе.
                </p>
                <span class="arrow">Перейти на GitHub &nearr;</span>
            </a>
        </section>

    <jsp:include page="/views/footer.jsp" />

    <script src="js/jquery-3.6.4.js"></script>
    <script defer src="js/bootstrap.bundle.min.js"></script>
</body>
</html>
