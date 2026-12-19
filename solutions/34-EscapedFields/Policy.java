package s34;

import java.util.*;

final class Policy {
    static boolean escape(char c, boolean pending) {
        return c == '~' && !pending;
    }
}
