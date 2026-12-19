package s13;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Set<String> seen = new TreeSet<>();
        Deque<String> todo = new ArrayDeque<>();
        todo.add(data.start);
        while (!todo.isEmpty()) {
            String u = todo.pop();
            if (Policy.blocked(u, data) || !seen.add(u)) continue;
            todo.addAll(data.graph.get(u));
        }
        seen.remove(data.start);
        return String.join(",", seen);
    }
}
