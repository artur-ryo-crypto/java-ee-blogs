package dao;

import domain.Author;
import domain.Blog;
import exception.DAOException;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/**
 * Репозиторий для таблицы blogs (Статьи блогов).
 * При выборке проставляет навигационное свойство author через
 * AuthorDbDAO — на JSP это позволяет писать ${blog.author}.
 *
 * @author Папоян А. А., группа ПИZ-331
 */
public class BlogDbDAO implements RepositoryDAO<Blog> {

    private static final String SELECT_ALL =
            "SELECT id, authorid, title, content, creation_date " +
            "FROM blogs ORDER BY creation_date DESC, id DESC";
    private static final String SELECT_BY_ID =
            "SELECT id, authorid, title, content, creation_date " +
            "FROM blogs WHERE id = ?";
    private static final String INSERT =
            "INSERT INTO blogs(authorid, title, content, creation_date) " +
            "VALUES(?, ?, ?, ?)";
    private static final String UPDATE =
            "UPDATE blogs SET authorid = ?, title = ?, content = ?, creation_date = ? " +
            "WHERE id = ?";
    private static final String DELETE =
            "DELETE FROM blogs WHERE id = ?";

    private final ConnectionBuilder builder = new DbConnectionBuilder();

    private Connection getConnection() throws SQLException {
        return builder.getConnection();
    }

    @Override
    public Long insert(Blog b) throws DAOException {
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(INSERT, new String[]{"id"})) {
            pst.setLong  (1, b.getIdAuthor());
            pst.setString(2, b.getTitle());
            pst.setString(3, b.getContent());
            pst.setDate  (4, Date.valueOf(b.getCreationDate()));
            pst.executeUpdate();
            try (ResultSet keys = pst.getGeneratedKeys()) {
                if (keys.next()) return keys.getLong(1);
                throw new DAOException("INSERT blogs: PK не получен");
            }
        } catch (SQLException e) {
            throw new DAOException("Не удалось добавить статью", e);
        }
    }

    @Override
    public void update(Blog b) throws DAOException {
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(UPDATE)) {
            pst.setLong  (1, b.getIdAuthor());
            pst.setString(2, b.getTitle());
            pst.setString(3, b.getContent());
            pst.setDate  (4, Date.valueOf(b.getCreationDate()));
            pst.setLong  (5, b.getId());
            int updated = pst.executeUpdate();
            if (updated == 0) {
                throw new DAOException("Статья id=" + b.getId() + " не найдена");
            }
        } catch (SQLException e) {
            throw new DAOException("Не удалось обновить статью", e);
        }
    }

    @Override
    public void delete(Long id) throws DAOException {
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(DELETE)) {
            pst.setLong(1, id);
            int deleted = pst.executeUpdate();
            if (deleted == 0) {
                throw new DAOException("Статья id=" + id + " не найдена");
            }
        } catch (SQLException e) {
            throw new DAOException("Не удалось удалить статью id=" + id, e);
        }
    }

    @Override
    public Blog findById(Long id) throws DAOException {
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(SELECT_BY_ID)) {
            pst.setLong(1, id);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) return fillBlog(rs);
                return null;
            }
        } catch (SQLException e) {
            throw new DAOException("Не удалось получить статью id=" + id, e);
        }
    }

    @Override
    public List<Blog> findAll() throws DAOException {
        // Подгружаем авторов и сопоставляем по id для O(1)-доступа.
        AuthorDbDAO authorsDao = new AuthorDbDAO();
        Map<Long, Author> authorsById = new HashMap<>();
        for (Author a : authorsDao.findAll()) {
            authorsById.put(a.getId(), a);
        }

        List<Blog> list = new LinkedList<>();
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(SELECT_ALL);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                Blog b = fillBlog(rs);
                b.setAuthor(authorsById.get(b.getIdAuthor()));
                list.add(b);
            }
            return list;
        } catch (SQLException e) {
            throw new DAOException("Не удалось получить список статей", e);
        }
    }

    private Blog fillBlog(ResultSet rs) throws SQLException {
        Date d = rs.getDate("creation_date");
        return new Blog(
                rs.getLong  ("id"),
                rs.getString("title"),
                rs.getString("content"),
                d != null ? d.toLocalDate() : null,
                rs.getLong  ("authorid"));
    }
}
