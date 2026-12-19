package s16;

import java.util.*;

final class Policy {
    static Map<String, Set<String>> links(Input d) {
        Map<String, Set<String>> m = new TreeMap<>();
        d.graph.forEach((u, vs) -> m.put(u, new HashSet<>(vs)));
        d.graph.forEach((u, vs) -> vs.forEach(v -> m.get(v).add(u)));
        return m;
    }
}
