package rippling.machine.coding.model;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AddQuestionRequest {

    @NotBlank(message = "title must not be blank")
    private final String title;
    @NotBlank(message = "description must not be blank")
    private final String description;
    @NotBlank(message = "creator must not be blank")
    private final String creator;

}
