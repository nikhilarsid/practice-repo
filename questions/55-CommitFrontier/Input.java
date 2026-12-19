package q55;

import java.util.*;

final class Input {
    final List<Row> rows = new ArrayList<>();

    Input(String raw) {
        for (String word : raw.split(" ")) {
            String[] p = word.split(":");
            rows.add(new Row(p[0], Integer.parseInt(p[1]), Integer.parseInt(p[2])));
        }
    }
}

record Row(String key, int offset, int value) {
}
