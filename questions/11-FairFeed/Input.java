package q11;

import java.util.*;

final class Input {
    final List<Item> rows = new ArrayList<>();
    final String key;
    final int limit;

    Input(String raw) {
        String[] parts = raw.split(" ");
        key = parts[0];
        limit = Integer.parseInt(parts[1]);
        for (String token : Arrays.copyOfRange(parts, 2, parts.length)) {
            String[] r = token.split(":");
            rows.add(new Item(r[0], r[1], Integer.parseInt(r[2])));
        }
    }
}

record Item(String id, String group, int score) {
}
