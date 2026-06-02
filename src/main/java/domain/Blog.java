package domain;

import java.time.LocalDate;

/**
 * Доменная сущность «Блог» (статья) — POJO-модель таблицы blogs.
 * Содержит навигационное свойство author типа Author —
 * заполняется в DAO-слое (см. BlogDbDAO.findAll).
 *
 * @author Папоян А. А., группа ПИZ-331
 */
public class Blog {

    private Long      id;
    private Long      idAuthor;
    private String    title;
    private String    content;
    private LocalDate creationDate;

    /** Навигационное свойство — заполненный объект автора. */
    private Author    author;

    public Blog() { }

    public Blog(String title, String content, LocalDate creationDate, Long idAuthor) {
        this.title = title;
        this.content = content;
        this.creationDate = creationDate;
        this.idAuthor = idAuthor;
    }

    public Blog(Long id, String title, String content, LocalDate creationDate, Long idAuthor) {
        this(title, content, creationDate, idAuthor);
        this.id = id;
    }

    public Long       getId()                  { return id; }
    public void       setId(Long id)           { this.id = id; }

    public Long       getIdAuthor()            { return idAuthor; }
    public void       setIdAuthor(Long id)     { this.idAuthor = id; }

    public String     getTitle()               { return title; }
    public void       setTitle(String s)       { this.title = s; }

    public String     getContent()             { return content; }
    public void       setContent(String s)     { this.content = s; }

    public LocalDate  getCreationDate()        { return creationDate; }
    public void       setCreationDate(LocalDate d) { this.creationDate = d; }

    /** В JSP ${blog.author} вернёт имя автора. */
    public String getAuthor() {
        return author != null ? author.getName() : "";
    }
    public Author getAuthorObject() { return author; }
    public void   setAuthor(Author a) {
        this.author = a;
        this.idAuthor = a != null ? a.getId() : null;
    }

    /** Короткий анонс (для отображения в таблице). */
    public String getShortContent() {
        if (content == null) return "";
        return content.length() > 110 ? content.substring(0, 107) + "…" : content;
    }
}
