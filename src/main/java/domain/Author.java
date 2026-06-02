package domain;

import java.time.LocalDate;

/**
 * Доменная сущность «Автор» — POJO-модель таблицы authors.
 * Соответствует варианту 5 предметной области из VarModels.
 *
 * @author Папоян А. А., группа ПИZ-331
 */
public class Author {

    private Long      id;
    private String    name;             // Имя (псевдоним) автора
    private LocalDate registrationDate; // Дата регистрации
    private String    email;            // Контактный e-mail (уникальный)

    /** Конструктор без аргументов — нужен фреймворкам сериализации. */
    public Author() { }

    /** Создание нового автора до сохранения в БД (id назначит serial). */
    public Author(String name, LocalDate registrationDate, String email) {
        this.name = name;
        this.registrationDate = registrationDate;
        this.email = email;
    }

    /** Восстановление автора из ResultSet или передача в форму. */
    public Author(Long id, String name, LocalDate registrationDate, String email) {
        this(name, registrationDate, email);
        this.id = id;
    }

    public Long       getId()                       { return id; }
    public void       setId(Long id)                { this.id = id; }

    public String     getName()                     { return name; }
    public void       setName(String s)             { this.name = s; }

    public LocalDate  getRegistrationDate()         { return registrationDate; }
    public void       setRegistrationDate(LocalDate d) { this.registrationDate = d; }

    public String     getEmail()                    { return email; }
    public void       setEmail(String s)            { this.email = s; }

    @Override
    public String toString() {
        return "Author {Id=" + id + ", Name=" + name +
               ", RegistrationDate=" + registrationDate +
               ", Email=" + email + "}";
    }
}
