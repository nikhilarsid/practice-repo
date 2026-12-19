package s15;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Map<String, Integer> counts = new TreeMap<>();
        data.graph.keySet().forEach(k -> counts.put(k, 0));
        data.graph.forEach((u, list) -> list.forEach(v -> counts.merge(v, 1, Integer::sum)));
        var ready = Policy.queue();
        counts.forEach((k, n) -> {
            if (n == 0) ready.add(k);
        });
        List<String> order = new ArrayList<>();
        while (!ready.isEmpty()) {
            String u = ready.remove();
            order.add(u);
            for (String v : data.graph.get(u)) {
                if (counts.merge(v, -1, Integer::sum) == 0) ready.add(v);
            }
        }
        return order.size() == counts.size() ? String.join(",", order) : "CYCLE";
    }
}
