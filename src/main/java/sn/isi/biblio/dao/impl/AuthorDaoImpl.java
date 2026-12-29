package sn.isi.biblio.dao.impl;

import sn.isi.biblio.config.DbConfig;
import sn.isi.biblio.dao.AuthorDao;
import sn.isi.biblio.model.Author;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class AuthorDaoImpl implements AuthorDao {
    private final String SELECT = "SELECT * FROM author";
    private final String ORDER = " ORDER BY last_name";
    private final String UPDATE = " UPDATE author set last_name=?, first_name=?, nationality=? WHERE id=?";
    private final String DELETE = "DELETE FROM author where id=?";

    private DbConfig db = new DbConfig();
    private int ok;
    private ResultSet rs;


    @Override
    public Author create(Author author) {
        String sql = "INSERT INTO author (last_name, first_name, nationality) VALUES (?,?,?) RETURNING id";
        try{
            db.initPrepar(sql);
            db.getPstm().setString(1, author.getLastName());
            db.getPstm().setString(2, author.getFirstName());
            db.getPstm().setString(3, author.getNationality());
//            ok = db.executeMAJ();
            rs = db.executeSelect();
            if (rs != null && rs.next())
                author.setId(rs.getInt("id"));
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }
        return author;
    }

    @Override
    public List<Author> getAll() {
        List<Author> authors = new ArrayList<>();
        String sql = SELECT + ORDER;
        try {
            db.initPrepar(sql);
            rs = db.executeSelect();
            while (rs != null &&  rs.next()){
                authors.add(mapRow(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }
        return authors;
    }

    @Override
    public Author getById(int id) {
        String sql = SELECT + " where id=?";
        Author author = null;
        try {
            db.initPrepar(sql);
            db.getPstm().setInt(1,id);
            rs = db.executeSelect();
            if (rs != null &&  rs.next()){
                author = mapRow(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }
        return author;
    }

    @Override
    public boolean update(Author author) {
        String sql = UPDATE;
        try{
            db.initPrepar(sql);
            db.getPstm().setString(1, author.getLastName());
            db.getPstm().setString(2, author.getFirstName());
            db.getPstm().setString(3, author.getNationality());
            db.getPstm().setInt(4, author.getId());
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

    @Override
    public List<Author> findByName(String keyword) {
        List<Author> authors = new ArrayList<>();
        String sql = SELECT +
                " WHERE LOWER(last_name) Like ?" +
                " OR LOWER(first_name) Like ?" +
                ORDER;
        try {
            db.initPrepar(sql);
            db.getPstm().setString(1,"%"+keyword.toLowerCase()+"%");
            db.getPstm().setString(2,"%"+keyword.toLowerCase()+"%");
            rs = db.executeSelect();
            while (rs != null &&  rs.next()){
                authors.add(mapRow(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }
        return authors;
    }

    @Override
    public List<Author> getAllByName(String name) {
        return List.of();
    }

    @Override
    public int countBooks(int authorId) {
        String sql =
                """ 
                 SELECT COUNT(*) AS count_books
                 FROM book
                 WHERE author_id=?
                """;
        int nb = 0;
        try{
            db.initPrepar(sql);
            db.getPstm().setInt(1,authorId);
            rs = db.executeSelect();
            if (rs != null && rs.next()){
                nb = rs.getInt("count_books");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }
        return nb;
    }

    private Author mapRow(ResultSet rs) throws SQLException {
        return Author.builder()
                .id(rs.getInt("id"))
                .lastName(rs.getString(2))
                .firstName(rs.getString(3))
                .nationality(rs.getString(4))
                .build();
    }
}