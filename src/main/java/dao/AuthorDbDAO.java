package dao;

import domain.Author;
import exception.DAOException;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

/**
 * Репозиторий для таблицы authors (Авторы блог-платформы).
 *
 * @author Папоян А. А., группа ПИZ-331
 */
public class AuthorDbDAO implements RepositoryDAO<Author> {

    private static final String SELECT_ALL =
            "SELECT id, name, registration_date, email " +
            "FROM authors ORDER BY name ASC";
    private static final String SELECT_BY_ID =
            "SELECT id, name, registration_date, email " +
            "FROM authors WHERE id = ?";
    private static final String INSERT =
            "INSERT INTO authors(name, registration_date, email) " +
            "VALUES(?, ?, ?)";
    private static final String UPDATE =
            "UPDATE authors SET name = ?, registration_date = ?, email = ? " +
            "WHERE id = ?";
    private static final String DELETE =
            "DELETE FROM authors WHERE id = ?";

    private final ConnectionBuilder builder = new DbConnectionBuilder();

    private Connection getConnection() throws SQLException {
        return builder.getConnection();
    }

    @Override
    public Long insert(Author author) throws DAOException {
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(INSERT, new String[]{"id"})) {
            pst.setString(1, author.getName());
            pst.setDate  (2, Date.valueOf(author.getRegistrationDate()));
            pst.setString(3, author.getEmail());
            pst.executeUpdate();
            try (ResultSet keys = pst.getGeneratedKeys()) {
                if (keys.next()) return keys.getLong(1);
                throw new DAOException("INSERT authors: PK не получен");
            }
        } catch (SQLException e) {
            throw new DAOException("Не удалось добавить автора", e);
        }
    }

    @Override
    public void update(Author author) throws DAOException {
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(UPDATE)) {
            pst.setString(1, author.getName());
            pst.setDate  (2, Date.valueOf(author.getRegistrationDate()));
            pst.setString(3, author.getEmail());
            pst.setLong  (4, author.getId());
            int updated = pst.executeUpdate();
            if (updated == 0) {
                throw new DAOException("Автор id=" + author.getId() + " не найден");
            }
        } catch (SQLException e) {
            throw new DAOException("Не удалось обновить автора", e);
        }
    }

    @Override
    public void delete(Long id) throws DAOException {
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(DELETE)) {
            pst.setLong(1, id);
            int deleted = pst.executeUpdate();
            if (deleted == 0) {
                throw new DAOException("Автор id=" + id + " не найден");
            }
        } catch (SQLException e) {
            throw new DAOException("Не удалось удалить автора id=" + id +
                    " (вероятно, есть связанные блог-записи)", e);
        }
    }

    @Override
    public Author findById(Long id) throws DAOException {
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(SELECT_BY_ID)) {
            pst.setLong(1, id);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) return fillAuthor(rs);
                return null;
            }
        } catch (SQLException e) {
            throw new DAOException("Не удалось получить автора id=" + id, e);
        }
    }

    @Override
    public List<Author> findAll() throws DAOException {
        List<Author> list = new LinkedList<>();
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(SELECT_ALL);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) list.add(fillAuthor(rs));
            return list;
        } catch (SQLException e) {
            throw new DAOException("Не удалось получить список авторов", e);
        }
    }

    private Author fillAuthor(ResultSet rs) throws SQLException {
        Date d = rs.getDate("registration_date");
        return new Author(
                rs.getLong("id"),
                rs.getString("name"),
                d != null ? d.toLocalDate() : null,
                rs.getString("email"));
    }
}
