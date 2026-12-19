package s48;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Map<Long, Integer> seen = new HashMap<>();
        long pairs = 0;
        for (long x : data.values) {
            pairs += Policy.complements(seen, (long)data.k - x);
            seen.merge(x, 1, Integer::sum);
        }
        return ""+pairs;
    }
}
