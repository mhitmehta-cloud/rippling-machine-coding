package rippling.machine.coding.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import rippling.machine.coding.model.Student;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;

@Component
public class StudentStore {

    private final Map<Integer, Student> students;

    @Autowired
    public StudentStore(Map<Integer, Student> students) {
        this.students = students;
    }

    public void save(final Student student) {
        students.put(student.getRollNumber(), student);
    }

    public Optional<Student> getById(Integer id) {
        return Optional.ofNullable(students.get(id));
    }

    public Collection<Student> getAll() {
        return students.values();
    }
}
