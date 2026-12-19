package s09;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        return String.join(",", data.rows.stream()
                .map(Item::id)
                .filter(x -> Policy.match(x, data.key))
                .map(Policy::fold)
                .distinct()
                .limit(data.limit)
                .toList());
    }
}
