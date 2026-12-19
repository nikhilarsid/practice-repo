package s51;

import java.util.*;

final class Policy {
    static void release(Deque<Integer> finishes, int now) {
        while (!finishes.isEmpty() && finishes.peek() <= now) finishes.remove();
    }
}
