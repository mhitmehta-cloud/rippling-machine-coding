package rippling.machine.coding.dao;

import org.springframework.stereotype.Component;
import rippling.machine.coding.model.Question;

import java.util.*;

@Component
public class UserStore {
    Set<String> users;

    public UserStore() {
        this.users = new HashSet<>();
        this.users.add("mhit.mehta@gmail.com");
    }

    public boolean userExists(String id) {
        return users.contains(id);
    }
}
