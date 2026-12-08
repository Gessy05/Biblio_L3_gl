package sn.isi.biblio.dao.impl;

import sn.isi.biblio.config.DatabaseConnection;
import sn.isi.biblio.dao.CategoryDao;
import sn.isi.biblio.model.Category;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

public class CategoryDaoImpl implements CategoryDao {

    @Override
    public Category create(Category category) {
        String sql = "INSERT INTO category (label) VALUES (?)";
        try (Connection cx = DatabaseConnection.getConnection();
             PreparedStatement ps = cx.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS))
        {
            ps.setString(1, category.getLabel());
            ps.executeUpdate();
            category.setId(ps.getGeneratedKeys().getInt("id"));

        }catch (SQLException e){
            e.printStackTrace();
        }
        return category;
    }

    @Override
    public List<Category> getAll() {
        return List.of();
    }

    @Override
    public Category getById(int id) {
        return null;
    }

    @Override
    public boolean update(Category category) {
        return false;
    }

    @Override
    public boolean delete(int id) {
        return false;
    }

    @Override
    public int countBooks(int Category_Id) {
        return 0;
    }
}
