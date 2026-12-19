package s19;

import java.util.*;

final class Policy {
    static void expire(Deque<Integer> q, int cutoff) {
        while (!q.isEmpty() && q.peek() <= cutoff) q.remove();
    }
}
