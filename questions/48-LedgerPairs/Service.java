package q48;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Map<Long, Integer> seen = new HashMap<>();
        long pairs = 0;
        for (long x : data.values) {
            seen.merge(x, 1, Integer::sum);
            pairs += Policy.complements(seen, (long)data.k - x);
        }
        return ""+pairs;
    }
}
