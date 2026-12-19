package s57;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Map<String, Integer> high = new HashMap<>();
        long total = 0;
        for (Row r : data.rows) {
            int max = high.getOrDefault(r.key(), 0);
            if (Policy.timely(r.offset(), max)) total += r.value();
            high.put(r.key(), Math.max(max, r.offset()));
        }
        return ""+total;
    }
}
