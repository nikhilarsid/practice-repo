package q08;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Map<String, Integer> prices = new LinkedHashMap<>();
        for (Item r : data.rows) {
            if (Policy.usable(r, data.key)) prices.merge(r.id(), r.score(), Math::max);
        }
        return String.join(",", prices.entrySet().stream()
                .limit(data.limit)
                .map(e -> e.getKey()+":"+e.getValue())
                .toList());
    }
}
