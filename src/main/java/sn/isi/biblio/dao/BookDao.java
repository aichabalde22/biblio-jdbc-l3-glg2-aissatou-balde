package sn.isi.biblio.dao;

import sn.isi.biblio.model.Author;
import sn.isi.biblio.model.Book;

import java.util.List;
import java.util.Optional;

public interface BookDao extends GenericDao<Book, String>{

    List<Book> findByTitle(String keyword);

}
