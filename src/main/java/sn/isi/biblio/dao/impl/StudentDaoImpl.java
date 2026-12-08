package sn.isi.biblio.dao.impl;

import sn.isi.biblio.dao.StudentDao;
import sn.isi.biblio.model.Student;

import java.util.List;

public class StudentDaoImpl implements StudentDao {
    @Override
    public Student create(Student student) {
        return null;
    }

    @Override
    public List<Student> getAll() {
        return List.of();
    }

    @Override
    public Student getById(int id) {
        return null;
    }

    @Override
    public boolean update(Student student) {
        return false;
    }

    @Override
    public boolean delete(int id) {
        return false;
    }
}
