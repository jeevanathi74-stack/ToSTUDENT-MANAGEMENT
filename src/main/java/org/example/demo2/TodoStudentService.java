package org.example.demo2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoStudentService {

    @Autowired
    private TodoStudentRepository repository;

    public TodoStudent save(TodoStudent student) {
        return repository.save(student);
    }

    public List<TodoStudent> getAll() {
        return repository.findAll();
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}


