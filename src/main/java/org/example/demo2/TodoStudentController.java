package org.example.demo2;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class TodoStudentController<Student> {

        @Autowired
        private TodoStudentService service;

        @PostMapping
        public TodoStudent add(@RequestBody TodoStudent Todostudent) {
            TodoStudent TodoStudent = null;
            return service.save(TodoStudent);
        }

        @GetMapping
        public List<TodoStudent> getAll() {
            return (List<TodoStudent>) service.getAll();
        }

        @DeleteMapping("/{id}")
        public void delete(@PathVariable Long id) {
            service.delete(id);
        }
    }


