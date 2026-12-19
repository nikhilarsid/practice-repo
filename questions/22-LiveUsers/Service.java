package q22;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Deque<Event> queue = new ArrayDeque<>();
        Map<String, Integer> counts = new HashMap<>();
        StringJoiner out = new StringJoiner(",");
        for (Event e : data.events) {
            while (!queue.isEmpty() && queue.peek().time() <= e.time() - data.span) Policy.drop(counts, queue.remove().key());
            queue.add(e);
            counts.merge(e.key(), 1, Integer::sum);
            out.add(""+counts.size());
        }
        return out.toString();
    }
}
