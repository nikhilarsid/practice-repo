package s44;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Map<Long, Integer> frequency = new HashMap<>();
        frequency.put(0L, 1);
        long sum = 0, count = 0;
        for (int x : data.values) {
            sum += x;
            count += frequency.getOrDefault(Policy.needed(sum, data.k), 0);
            frequency.merge(sum, 1, Integer::sum);
        }
        return ""+count;
    }
}
