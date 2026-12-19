package s55;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Map<String, Policy.Cursor> cursors = new HashMap<>();
        StringJoiner out = new StringJoiner(",");
        for (Row row : data.rows) {
            var c = cursors.computeIfAbsent(row.key(), k -> new Policy.Cursor());
            out.add(""+c.accept(row.offset()));
        }
        return out.toString();
    }
}
