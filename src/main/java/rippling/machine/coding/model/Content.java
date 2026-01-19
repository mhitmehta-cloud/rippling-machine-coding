package rippling.machine.coding.model;

import lombok.Data;

@Data
public class Content {
    private final String description;
    private final String id;
    private final String creator;
    private final long createdAt;

    public Content(String description, String id, String creator) {
        this.description = description;
        this.id = id;
        this.creator = creator;
        this.createdAt = System.currentTimeMillis();
    }
}
