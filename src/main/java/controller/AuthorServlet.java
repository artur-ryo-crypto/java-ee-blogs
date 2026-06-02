package controller;

import dao.AuthorDbDAO;
import dao.RepositoryDAO;
import domain.Author;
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
 * Сервлет раздела «Авторы». Поддерживает CRUD:
 *   GET  /author                              — список авторов
 *   GET  /author?action=edit&id=...           — режим редактирования
 *   GET  /author?action=delete&id=...         — удаление (с redirect)
 *   POST /author (без id)                     — INSERT нового автора
 *   POST /author (с hidden id)                — UPDATE существующего автора
 *
 * @author Папоян А. А., группа ПИZ-331
 */
@WebServlet("/author")
public class AuthorServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final RepositoryDAO<Author> authorDao = new AuthorDbDAO();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        String idStr  = request.getParameter("id");

        try {
            if ("delete".equals(action) && idStr != null) {
                authorDao.delete(Long.parseLong(idStr));
                response.sendRedirect(request.getContextPath() + "/author");
                return;
            }
            if ("edit".equals(action) && idStr != null) {
                Author editAuthor = authorDao.findById(Long.parseLong(idStr));
                request.setAttribute("editAuthor", editAuthor);
            }
            request.setAttribute("authors", authorDao.findAll());
            request.getRequestDispatcher("/views/author.jsp")
                   .forward(request, response);
        } catch (DAOException | NumberFormatException e) {
            request.setAttribute("error", e.getMessage());
            request.setAttribute("authors", new LinkedList<Author>());
            request.getRequestDispatcher("/views/author.jsp")
                   .forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String idStr            = request.getParameter("id");
        String name             = request.getParameter("name");
        String registrationStr  = request.getParameter("registrationDate");
        String email            = request.getParameter("email");

        if (isBlank(name) || isBlank(registrationStr) || isBlank(email)) {
            request.setAttribute("error",
                    "Имя, дата регистрации и email обязательны");
            doGet(request, response);
            return;
        }

        try {
            LocalDate registrationDate = LocalDate.parse(registrationStr);
            if (idStr != null && !idStr.isEmpty()) {
                authorDao.update(new Author(
                        Long.parseLong(idStr),
                        name.trim(), registrationDate, email.trim()));
            } else {
                authorDao.insert(new Author(
                        name.trim(), registrationDate, email.trim()));
            }
            response.sendRedirect(request.getContextPath() + "/author");
        } catch (DAOException | NumberFormatException | DateTimeParseException e) {
            request.setAttribute("error", e.getMessage());
            doGet(request, response);
        }
    }

    private static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}
