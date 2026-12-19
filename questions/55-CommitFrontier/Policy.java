package q55;

import java.util.*;

final class Policy {
    static class Cursor {
        int next;
        Set<Integer> pending = new HashSet<>();
        int accept(int offset) {
            if (offset >= next) pending.add(offset);
            if (pending.remove(next)) next++;
            return next;
        }
    }
}
