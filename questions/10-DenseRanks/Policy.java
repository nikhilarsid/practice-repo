package q10;

import java.util.*;

final class Policy {
    static Map<Integer, List<String>> bands() {
        return new TreeMap<>(Comparator.naturalOrder());
    }
}
