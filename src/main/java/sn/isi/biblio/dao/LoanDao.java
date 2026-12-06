package sn.isi.biblio.dao;

import sn.isi.biblio.model.Author;
import sn.isi.biblio.model.Loan;

import java.util.List;
import java.util.Optional;

public interface LoanDao extends GenericDao<Loan, String>{

    List<Loan> findOverdue();

}
