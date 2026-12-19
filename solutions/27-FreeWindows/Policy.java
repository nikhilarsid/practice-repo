package s27;

import java.util.*;

final class Policy {
    static int advance(int cursor, Slot s) {
        return Math.max(cursor, s.end());
    }
}
