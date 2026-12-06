package sn.isi.biblio.dao;

import sn.isi.biblio.model.Category;

import java.util.List;
import java.util.Optional;

public class CategoryDaoImpl implements CategoryDao{
    @Override
    public Category save(Category entity) {
        return null;
    }

    @Override
    public Optional<Category> findById(String s) {
        return Optional.empty();
    }

    @Override
    public List<Category> findAll() {
        return List.of();
    }

    @Override
    public boolean update(Category entity) {
        return false;
    }

    @Override
    public boolean deleteById(String s) {
        return false;
    }
}
