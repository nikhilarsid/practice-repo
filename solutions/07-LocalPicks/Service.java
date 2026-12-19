package s07;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        return data.rows.stream()
                .filter(r -> Policy.local(r, data.key))
                .sorted(Policy.order())
                .limit(data.limit)
                .map(Item::id)
                .collect(java.util.stream.Collectors.joining(","));
    }
}
