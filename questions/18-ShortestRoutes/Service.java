package q18;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Map<String, Integer> depth = new HashMap<>();
        Map<String, Long> ways = new HashMap<>();
        Deque<String> q = new ArrayDeque<>();
        q.add(data.start);
        depth.put(data.start, 0);
        ways.put(data.start, 1L);
        while (!q.isEmpty()) {
            String u = q.remove();
            int next = depth.get(u) + 1;
            for (String v : Policy.neighbors(data.graph.get(u))) {
                if (depth.putIfAbsent(v, next) == null) q.add(v);
                if (depth.get(v) <= next) ways.merge(v, ways.get(u), (a, b) -> (a + b) % 1000000007);
            }
        }
        return ways.getOrDefault(data.end, 0L).toString();
    }
}
