package q09;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        return String.join(",", data.rows.stream()
                .map(Item::id)
                .filter(x -> Policy.match(x, data.key))
                .limit(data.limit)
                .distinct()
                .map(Policy::fold)
                .toList());
    }
}
