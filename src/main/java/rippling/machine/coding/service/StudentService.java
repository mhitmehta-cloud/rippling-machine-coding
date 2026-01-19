package rippling.machine.coding.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import rippling.machine.coding.dao.StudentStore;
import rippling.machine.coding.factory.RollNumberGenerator;
import rippling.machine.coding.factory.StudentComparatorFactory;
import rippling.machine.coding.model.Student;
import rippling.machine.coding.model.enums.RankingType;

import java.util.List;
import java.util.UUID;

@Service
public class StudentService {

    private final StudentStore studentStore;
    private final StudentComparatorFactory factory;

    @Autowired
    public StudentService(final StudentStore studentStore,
                          final StudentComparatorFactory factory) {
        this.studentStore = studentStore;
        this.factory = factory;
    }

    public Integer createStudent(String firstName, String lastName, int age) {
        int id = RollNumberGenerator.getNextRollNumber();
        Student student = new Student(id, firstName, lastName, age);
        studentStore.save(student);
        return id;
    }

    public List<Student> listStudents(final RankingType rankingType,
                                      final int limit) {
        return studentStore.getAll().stream()
                .sorted(factory.getStudentComparator(rankingType))
                .limit(limit)
                .toList();
    }
}
