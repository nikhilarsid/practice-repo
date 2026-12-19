package s14;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Map<String, Integer> dist = new HashMap<>();
        Deque<String> q = new ArrayDeque<>();
        dist.put(data.start, 0);
        q.add(data.start);
        while (!q.isEmpty()) {
            String u = Policy.next(q);
            for (String v : data.graph.get(u)) {
                if (dist.putIfAbsent(v, dist.get(u) + 1) == null) q.add(v);
            }
        }
        return dist.getOrDefault(data.end, -1).toString();
    }
}
