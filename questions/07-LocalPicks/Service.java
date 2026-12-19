package q07;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        return data.rows.stream()
                .limit(data.limit)
                .filter(r -> Policy.local(r, data.key))
                .sorted(Policy.order())
                .distinct()
                .map(Item::id)
                .collect(java.util.stream.Collectors.joining(","));
    }
}
