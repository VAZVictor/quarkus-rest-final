package org.acme.service;

import jakarta.enterprise.context.ApplicationScoped;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.acme.Student;

import java.util.HashMap;
import java.util.Map;

@Getter
@Accessors(fluent = true)
@ApplicationScoped
public class DatabaseService {
    @Setter
    private Long nextId = 1L;
    private final Map<Long, Student> students = new HashMap<>();
}