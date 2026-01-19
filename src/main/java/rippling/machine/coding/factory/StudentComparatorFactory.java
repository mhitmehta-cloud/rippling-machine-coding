package rippling.machine.coding.factory;

import org.springframework.stereotype.Component;
import rippling.machine.coding.model.Student;
import rippling.machine.coding.model.enums.RankingType;

import java.util.Comparator;

@Component
public class StudentComparatorFactory {

    public Comparator<Student> getStudentComparator(RankingType type) {
        switch (type) {
            case ROLL_NUMBER: {
                return Comparator.comparing(Student::getRollNumber);
            }
            case AGE: {
                return Comparator.comparingInt(Student::getAge);
            }
            default:
                throw new IllegalArgumentException("Invalid ranking type: " + type);
        }
    }
}
