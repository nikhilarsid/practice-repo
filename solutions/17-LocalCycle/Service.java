package s17;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Set<String> visited = new HashSet<>();
        for (String root : List.of(data.start)) {
            if (Policy.cycle(root, data, new HashSet<>(), visited)) return "YES";
        }
        return "NO";
    }
}
