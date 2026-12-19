package s36;

import java.util.*;

final class Policy {
    static boolean closes(Deque<String> open, String name) {
        return !open.isEmpty() && open.removeLast().equals(name);
    }
}
