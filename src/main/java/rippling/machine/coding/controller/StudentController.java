package rippling.machine.coding.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rippling.machine.coding.model.AddStudentRequest;
import rippling.machine.coding.model.Student;
import rippling.machine.coding.model.enums.RankingType;
import rippling.machine.coding.service.StudentService;

import java.util.ArrayList;
import java.util.List;


@RestController
@RequestMapping("/student")
public class StudentController {

    private static final Integer LIMIT = 100;
    private final StudentService studentService;

    @Autowired
    public StudentController(final StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/add/student")
    public ResponseEntity<Integer> addStudent(
            @RequestBody @Valid final AddStudentRequest request) {
        Integer id = studentService.createStudent(
                request.getFirstName(),
                request.getLastName(),
                request.getAge()
        );
        return ResponseEntity.ok(id);
    }

    @GetMapping("/get/students")
    public ResponseEntity<List<Student>> getStudents(
            @RequestParam final RankingType rankingType) {
        List<Student> studentList =
                studentService.listStudents(rankingType, LIMIT);
        return ResponseEntity.ok(studentList);
    }
}
