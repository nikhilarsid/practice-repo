package s19;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Map<String, Deque<Integer>> windows = new HashMap<>();
        StringBuilder out = new StringBuilder();
        for (Event e : data.events) {
            var q = windows.computeIfAbsent(e.key(), k -> new ArrayDeque<>());
            Policy.expire(q, e.time() - data.span);
            boolean ok = q.size() < 2;
            out.append(ok ? "Y" : "N");
            if (ok) q.add(e.time());
        }
        return out.toString();
    }
}
