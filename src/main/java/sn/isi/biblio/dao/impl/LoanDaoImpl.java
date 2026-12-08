package sn.isi.biblio.dao.impl;

import sn.isi.biblio.dao.LoanDao;
import sn.isi.biblio.model.Loan;
import sn.isi.biblio.model.Student;

import java.util.List;

public class LoanDaoImpl implements LoanDao {

    @Override
    public Loan create(Loan loan) {
        return null;
    }

    @Override
    public List<Loan> getAll() {
        return List.of();
    }

    @Override
    public Loan getById(int id) {
        return null;
    }

    @Override
    public boolean update(Loan loan) {
        return false;
    }

    @Override
    public boolean delete(int id) {
        return false;
    }
}
