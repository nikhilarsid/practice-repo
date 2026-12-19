package s22;

import java.util.*;

final class Policy {
    static void drop(Map<String, Integer> counts, String key) {
        if (counts.merge(key, -1, Integer::sum) == 0) counts.remove(key);
    }
}
