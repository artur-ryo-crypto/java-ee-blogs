package controller;

import dao.AuthorDbDAO;
import dao.BlogDbDAO;
import dao.RepositoryDAO;
import domain.Author;
import domain.Blog;
import exception.DAOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.LinkedList;

/**
 * Сервлет раздела «Блоги» (статьи). CRUD-функционал:
 *   GET  /blog                              — список статей
 *   GET  /blog?action=edit&id=...           — режим редактирования
 *   GET  /blog?action=delete&id=...         — удаление
 *   POST /blog (без id)                     — INSERT
 *   POST /blog (с hidden id)                — UPDATE
 *
 * @author Папоян А. А., группа ПИZ-331
 */
@WebServlet("/blog")
public class BlogServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final RepositoryDAO<Blog>   blogDao   = new BlogDbDAO();
    private final RepositoryDAO<Author> authorDao = new AuthorDbDAO();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        String idStr  = request.getParameter("id");

        try {
            if ("delete".equals(action) && idStr != null) {
                blogDao.delete(Long.parseLong(idStr));
                response.sendRedirect(request.getContextPath() + "/blog");
                return;
            }
            if ("edit".equals(action) && idStr != null) {
                Blog editBlog = blogDao.findById(Long.parseLong(idStr));
                request.setAttribute("editBlog", editBlog);
            }
            request.setAttribute("blogs",   blogDao.findAll());
            request.setAttribute("authors", authorDao.findAll());
            request.getRequestDispatcher("/views/blog.jsp")
                   .forward(request, response);
        } catch (DAOException | NumberFormatException e) {
            request.setAttribute("error", e.getMessage());
            request.setAttribute("blogs",   new LinkedList<Blog>());
            request.setAttribute("authors", new LinkedList<Author>());
            request.getRequestDispatcher("/views/blog.jsp")
                   .forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String idStr        = request.getParameter("id");
        String title        = request.getParameter("title");
        String content      = request.getParameter("content");
        String creationStr  = request.getParameter("creationDate");
        String authorIdStr  = request.getParameter("idAuthor");

        if (isBlank(title) || isBlank(content)
                || isBlank(authorIdStr) || isBlank(creationStr)) {
            request.setAttribute("error",
                    "Заголовок, содержание, автор и дата создания обязательны");
            doGet(request, response);
            return;
        }

        try {
            Long      idAuthor = Long.parseLong(authorIdStr);
            LocalDate creation = LocalDate.parse(creationStr);

            if (idStr != null && !idStr.isEmpty()) {
                blogDao.update(new Blog(
                        Long.parseLong(idStr),
                        title.trim(), content.trim(), creation, idAuthor));
            } else {
                blogDao.insert(new Blog(
                        title.trim(), content.trim(), creation, idAuthor));
            }
            response.sendRedirect(request.getContextPath() + "/blog");
        } catch (DAOException | NumberFormatException | DateTimeParseException e) {
            request.setAttribute("error", e.getMessage());
            doGet(request, response);
        }
    }

    private static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}
