package rippling.machine.coding.model;

import lombok.Getter;

@Getter
public class Question extends Content {
    private final String title;

    public Question(
            String title,
            String id,
            String creator,
            String description) {
        super(description, id, creator);
        this.title = title;
    }
}
