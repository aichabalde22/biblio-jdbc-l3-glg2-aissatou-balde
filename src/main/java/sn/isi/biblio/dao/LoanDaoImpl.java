package sn.isi.biblio.dao;

import sn.isi.biblio.model.Loan;

import java.util.List;
import java.util.Optional;

public class LoanDaoImpl implements LoanDao{
    @Override
    public Loan save(Loan entity) {
        return null;
    }

    @Override
    public Optional<Loan> findById(String s) {
        return Optional.empty();
    }

    @Override
    public List<Loan> findAll() {
        return List.of();
    }

    @Override
    public boolean update(Loan entity) {
        return false;
    }

    @Override
    public boolean deleteById(String s) {
        return false;
    }

    @Override
    public List<Loan> findOverdue() {
        return List.of();
    }
}
