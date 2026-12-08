package sn.isi.biblio;

import sn.isi.biblio.config.DatabaseConnection;
import sn.isi.biblio.dao.CategoryDao;
import sn.isi.biblio.dao.impl.CategoryDaoImpl;
import sn.isi.biblio.model.Category;

import java.sql.Connection;
import java.sql.SQLException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() throws SQLException {
        CategoryDao dao = new CategoryDaoImpl();
        Category c = Category.builder().label("Geographie").build();
        Category cat = dao.create(c);
        System.out.println(cat);
    }
}
