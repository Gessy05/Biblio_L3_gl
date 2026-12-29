package sn.isi.biblio;

import sn.isi.biblio.dao.CategoryDao;
import sn.isi.biblio.dao.impl.CategoryDaoImpl;
import sn.isi.biblio.model.Category;
import sn.isi.biblio.service.BookService;

import java.sql.SQLException;

import static org.postgresql.core.Oid.UUID;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() throws SQLException {
       /* CategoryDao dao = new CategoryDaoImpl();
        Category c = Category.builder().label("Geographie").build();
        Category cat = dao.create(c);
        System.out.println(cat);*/
        // IO.println(UUID.randomUUID()); la suivante a est aussi son equivalente
        IO.println(UUID);
        BookService bookService = new BookService();
        IO.println(bookService.saveBook());
    }
}
