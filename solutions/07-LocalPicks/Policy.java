package s07;

import java.util.*;

final class Policy {
    static boolean local(Item r, String key) {
        return r.group().equals(key);
    }

    static Comparator<Item> order() {
        return Comparator.comparingInt(Item::score).reversed().thenComparing(Item::id);
    }
}
