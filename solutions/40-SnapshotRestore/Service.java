package s40;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Store<List<String>> live = new Store<>(), saved = new Store<>();
        StringJoiner out = new StringJoiner(",");
        for (Command c : data.commands) {
            String id = c.key()+"/"+c.value();
            List<String> rows = live.read(c.key());
            if (rows == null) rows = new ArrayList<>();
            switch (c.op()) {
                case "ADD" -> rows.add(c.value());
                case "SAVE" -> saved.save(id, Policy.copy(rows));
                case "LOAD" -> {
                    if (saved.read(id) != null) rows = Policy.copy(saved.read(id));
                }
                case "GET" -> out.add(rows.isEmpty() ? "EMPTY" : String.join("/", rows));
            }
            live.save(c.key(), rows);
        }
        return out.toString();
    }
}
