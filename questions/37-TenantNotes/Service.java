package q37;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Store<String> notes = new Store<>();
        StringJoiner result = new StringJoiner(",");
        for (Command c : data.commands) {
            String id = Policy.id(c);
            switch (c.op()) {
                case "PUT" -> notes.save(id, c.value());
                case "GET" -> result.add(Objects.requireNonNullElse(notes.read(id), "MISSING"));
                case "DEL" -> notes.save(id, "");
            }
        }
        return result.toString();
    }
}
