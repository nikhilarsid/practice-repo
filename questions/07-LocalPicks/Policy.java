package q07;

import java.util.*;

final class Policy {
    static boolean local(Item r, String key) {
        return r.group().startsWith(key);
    }

    static Comparator<Item> order() {
        return Comparator.comparingInt(Item::score).thenComparing(Item::id);
    }
}
