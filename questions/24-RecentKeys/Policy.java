package q24;

import java.util.*;

final class Policy {
    static LinkedHashMap<String, Boolean> cache() {
        return new LinkedHashMap<>(16, 0.75f, false);
    }
}
