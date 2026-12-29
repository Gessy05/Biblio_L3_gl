package sn.isi.biblio.dao.impl;

import sn.isi.biblio.config.DbConfig;
import sn.isi.biblio.dao.BookDao;
import sn.isi.biblio.model.Author;
import sn.isi.biblio.model.Book;

import javax.swing.text.html.Option;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class BookDaoImpl implements BookDao {
    private final String SELECT = "SELECT * FROM book";
    private final String ORDER = " ORDER BY publication_year";
    private final String UPDATE = " UPDATE book set title=?, publication_year=?, publisher=?, page_count=? WHERE id=?";
    private final String DELETE = "DELETE FROM book where id=?";


    private DbConfig db = new DbConfig();
    private int ok;
    private ResultSet rs;

    @Override
    public List<Book> getAllByPublicationYear(int year) {
        List<Book> books = new ArrayList<>();
        String sql = SELECT + " WHERE publication_year=?" +ORDER;
        try {
            db.initPrepar(sql);
            rs = db.executeSelect();
            while (rs != null &&  rs.next()){
                books.add(mapRow(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }
        return books;
    }

    @Override
    public List<Book> search(String keyword) {
        return List.of();
    }

    @Override
    public Optional<Book> findByIsbn(String isbn) {
        String sql = SELECT + " where isbn=?";
        Optional<Book> book = Optional.empty();
        try {
            db.initPrepar(sql);
            db.getPstm().setString(1,isbn);
            rs = db.executeSelect();
            if (rs != null &&  rs.next()){
                book = Optional.ofNullable(mapRow(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }
        return book;

    }

    @Override
    public List<Book> findByTitle(String keyword) {
        List<Book> books = new ArrayList<>();
        String sql = SELECT +
                " WHERE title Like '?'" +
                ORDER;
        try {
            db.initPrepar(sql);
            db.getPstm().setString(1,"%"+keyword.toLowerCase()+"%");
            db.getPstm().setString(2,"%"+keyword.toLowerCase()+"%");
            rs = db.executeSelect();
            while (rs != null &&  rs.next()){
                books.add(mapRow(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }
        return books;
    }

    @Override
    public Book create(Book book) {
        String sql = "INSERT INTO book (isbn, title, publication_year, publisher, page_count, author_id) VALUES (?,?,?,?,?,?) RETURNING id";
        try{
            db.initPrepar(sql);
            db.getPstm().setString(1, book.getIsbn());
            db.getPstm().setString(2, book.getTitle());
            db.getPstm().setInt(3, book.getPublicationYear());
            db.getPstm().setString(4, book.getPublisher());
            db.getPstm().setInt(5, book.getPageCount());
            db.getPstm().setInt(6, book.getAuthor().getId());
//            ok = db.executeMAJ();
            rs = db.executeSelect();
            if (rs != null && rs.next())
                book.setId(rs.getInt("id"));
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }
        return book;
    }

    @Override
    public List<Book> getAll() {
        List<Book> books = new ArrayList<>();
        String sql = SELECT + ORDER;
        try {
            db.initPrepar(sql);
            rs = db.executeSelect();
            while (rs != null &&  rs.next()){
                books.add(mapRow(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }
        return books;
    }

    @Override
    public Book getById(int id) {
        String sql = SELECT + " where id=?";
        Book book = null;
        try {
            db.initPrepar(sql);
            db.getPstm().setInt(1,id);
            rs = db.executeSelect();
            if (rs != null &&  rs.next()){
                book = mapRow(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }
        return book;
    }

    @Override
    public boolean update(Book book) {
        String sql = UPDATE;
        try{
            db.initPrepar(sql);
            db.getPstm().setString(1, book.getTitle());
            db.getPstm().setInt(2, book.getPublicationYear());
            db.getPstm().setString(3, book.getPublisher());
            db.getPstm().setInt(4, book.getPageCount());
            db.getPstm().setInt(5, book.getId());
            ok = db.executeMAJ();
        } catch (SQLException e){
            e.printStackTrace();
        } finally {
            db.close();
        }
        return ok == 1;
    }

    @Override
    public boolean delete(int id) {
        String sql = DELETE;
        try{
            db.initPrepar(sql);
            db.getPstm().setInt(1, id);
            ok = db.executeMAJ();
        } catch (SQLException e){
            e.printStackTrace();
        } finally {
            db.close();
        }
        return ok == 1;
    }

    private Book mapRow(ResultSet rs) throws SQLException {
        Author author = new Author();
        author.setId(rs.getInt("author_id"));

        return Book.builder()
                .id(rs.getInt("id"))
                .isbn(rs.getString(2))
                .title(rs.getString(3))
                .publicationYear(rs.getInt("publication_year"))
                .publisher(rs.getString("publisher"))
                .pageCount(rs.getInt("page_count"))
                .author(author)
                .build();
    }
}