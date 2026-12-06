package sn.isi.biblio.dao;

import sn.isi.biblio.model.Book;

import java.util.List;
import java.util.Optional;

public class BookDaoImpl implements BookDao{
    @Override
    public Book save(Book entity) {
        return null;
    }

    @Override
    public Optional<Book> findById(String s) {
        return Optional.empty();
    }

    @Override
    public List<Book> findAll() {
        return List.of();
    }

    @Override
    public boolean update(Book entity) {
        return false;
    }

    @Override
    public boolean deleteById(String s) {
        return false;
    }

    @Override
    public List<Book> findByTitle(String keyword) {
        return List.of();
    }
}
