package q22;

import java.util.*;

final class Policy {
    static void drop(Map<String, Integer> counts, String key) {
        if (counts.merge(key, -1, Integer::sum) <= 1) counts.remove(key);
    }
}
