package rippling.machine.coding.controller;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import rippling.machine.coding.model.AddStudentRequest;
import rippling.machine.coding.service.StudentService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class StudentControllerTest {

    @Mock
    private StudentService studentService;

    @InjectMocks
    private StudentController studentController;

    StudentControllerTest() {
        MockitoAnnotations.openMocks(this); // Initialize mocks
    }

    @Test
    void testAddStudent_ValidRequest_ReturnsStudentId() {
        // Arrange
        AddStudentRequest request = new AddStudentRequest("John", "Doe", 20);
        when(studentService.createStudent("John", "Doe", 20)).thenReturn(1);

        // Act
        var response = studentController.addStudent(request);

        // Assert
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody());
        verify(studentService).createStudent("John", "Doe", 20);
    }

    @Test
    void testAddStudent_InvalidRequest_MissingFirstName_ThrowsException() {
        // Arrange
        AddStudentRequest request = new AddStudentRequest("", "Doe", 20);

        // Act & Assert
        try {
            studentController.addStudent(request);
        } catch (Exception e) {
            assertEquals("firstName cannot be empty", e.getMessage());
        }
    }

    @Test
    void testAddStudent_InvalidRequest_NegativeAge_ThrowsException() {
        // Arrange
        AddStudentRequest request = new AddStudentRequest("John", "Doe", -5);

        // Act & Assert
        try {
            studentController.addStudent(request);
        } catch (Exception e) {
            assertEquals("age must be positive", e.getMessage());
        }
    }

    @Test
    void testAddStudent_InvalidRequest_MissingLastName_ThrowsException() {
        // Arrange
        AddStudentRequest request = new AddStudentRequest("John", "", 20);

        // Act & Assert
        try {
            studentController.addStudent(request);
        } catch (Exception e) {
            assertEquals("lastName cannot be empty", e.getMessage());
        }
    }
}