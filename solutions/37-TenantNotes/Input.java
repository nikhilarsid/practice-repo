package s37;

import java.util.*;

final class Input {
    final List<Command> commands = new ArrayList<>();

    Input(String raw) {
        for (String token : raw.split(" ")) {
            String[] p = token.split(":");
            commands.add(new Command(p[0], p[1], p[2]));
        }
    }
}

record Command(String op, String key, String value) {
}

class Store<T> {
    private final Map<String, T> rows = new LinkedHashMap<>();

    T read(String id) {
        return rows.get(id);
    }

    void save(String id, T value) {
        rows.put(id, value);
    }

    void delete(String id) {
        rows.remove(id);
    }

    int size() {
        return rows.size();
    }
}
