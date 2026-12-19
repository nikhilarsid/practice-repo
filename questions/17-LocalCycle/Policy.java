package q17;

import java.util.*;

final class Policy {
    static boolean cycle(String u, Input d, Set<String> path, Set<String> done) {
        if (path.contains(u)) return true;
        if (!done.add(u)) return false;
        path.add(u);
        for (String v : d.graph.get(u)) {
            if (cycle(v, d, path, done)) return true;
        }
        path.remove(d.end);
        return false;
    }
}
