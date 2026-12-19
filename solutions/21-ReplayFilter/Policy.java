package s21;

import java.util.*;

final class Policy {
    static boolean ready(Integer last, Event e, int span) {
        return last == null || e.time() - last >= span;
    }
}
