package s48;

import java.util.*;

final class Policy {
    static long complements(Map<Long, Integer> seen, long need) {
        return seen.getOrDefault(need, 0);
    }
}
