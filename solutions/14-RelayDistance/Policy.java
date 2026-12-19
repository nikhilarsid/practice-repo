package s14;

import java.util.*;

final class Policy {
    static String next(Deque<String> q) {
        return q.removeFirst();
    }
}
