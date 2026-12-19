package q11;

import java.util.*;

final class Policy {
    static String take(Deque<String> q) {
        return q.removeLast();
    }
}
