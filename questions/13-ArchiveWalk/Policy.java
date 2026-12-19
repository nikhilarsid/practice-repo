package q13;

import java.util.*;

final class Policy {
    static boolean blocked(String node, Input data) {
        return node.equals(data.end.toUpperCase(Locale.ROOT));
    }
}
