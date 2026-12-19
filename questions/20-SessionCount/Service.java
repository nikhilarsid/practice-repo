package q20;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Map<String, Integer> last = new HashMap<>();
        int total = 0;
        for (Event e : data.events) {
            if (Policy.fresh(last.get(e.key()), e.time(), data.span)) total++;
            last.putIfAbsent(e.key(), e.time());
        }
        return ""+total;
    }
}
