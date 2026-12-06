package sn.isi.biblio.dao;

import sn.isi.biblio.model.Student;

import java.util.List;
import java.util.Optional;

public class StudentDaoImpl implements StudentDao{
    @Override
    public Student save(Student entity) {
        return null;
    }

    @Override
    public Optional<Student> findById(String s) {
        return Optional.empty();
    }

    @Override
    public List<Student> findAll() {
        return List.of();
    }

    @Override
    public boolean update(Student entity) {
        return false;
    }

    @Override
    public boolean deleteById(String s) {
        return false;
    }
}
