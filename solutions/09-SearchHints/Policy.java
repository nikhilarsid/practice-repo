package s09;

import java.util.*;

final class Policy {
    static String fold(String s) {
        return s.toLowerCase(Locale.ROOT);
    }

    static boolean match(String id, String key) {
        return fold(id).startsWith(fold(key));
    }
}
