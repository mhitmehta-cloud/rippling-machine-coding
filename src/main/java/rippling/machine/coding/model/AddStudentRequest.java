package rippling.machine.coding.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class AddStudentRequest {

    @NotBlank(message = "firstName cannot be empty")
    private final String firstName;
    @NotBlank(message = "lastName cannot be empty")
    private final String lastName;
    @Positive(message = "age must be positive")
    private final int age;
}

