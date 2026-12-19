package q16;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        var links = Policy.links(data);
        Set<String> seen = new HashSet<>();
        int count = 0;
        for (String root : links.keySet()) {
            if (links.get(root).isEmpty()) continue;
            count++;
            Deque<String> q = new ArrayDeque<>();
            q.add(root);
            while (!q.isEmpty()) {
                String u = q.pop();
                if (seen.add(u)) q.addAll(links.get(u));
            }
        }
        return ""+count;
    }
}
