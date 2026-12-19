package s11;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Map<String, Deque<String>> groups = new LinkedHashMap<>();
        for (Item r : data.rows) {
            if (!r.group().equals(data.key)) groups.computeIfAbsent(r.group(), k -> new ArrayDeque<>()).add(r.id());
        }
        List<String> out = new ArrayList<>();
        while (out.size() < data.limit) {
            int before = out.size();
            for (var q : groups.values()) {
                if (!q.isEmpty() && out.size() < data.limit) out.add(Policy.take(q));
            }
            if (before == out.size()) break;
        }
        return String.join(",", out);
    }
}
