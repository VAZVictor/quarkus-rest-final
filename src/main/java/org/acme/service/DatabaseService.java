package org.acme.service;

import jakarta.enterprise.context.ApplicationScoped;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.acme.Student;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Getter
@Accessors(fluent = true)
@ApplicationScoped
public class DatabaseService {
    private Long nextId = 1L;
    private final Map<Long, Student> students = new HashMap<>();

    public void reset() {
        students.clear();
        nextId = 1L;
    }

    public Long inc() {
        return nextId++;
    }

    public Student getStudent(long id) { return students.get(id); }

    public Collection<Student> getStudents() { return students.values(); }

    public void addStudent(Student s) { students.put(s.getId(), s); }

    public void delStudent(long id) { students.remove(id); }

    public boolean containsStudent(long id) { return students.containsKey(id); }
}