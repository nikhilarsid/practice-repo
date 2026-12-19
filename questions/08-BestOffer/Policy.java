package q08;

import java.util.*;

final class Policy {
    static boolean usable(Item x, String key) {
        return x.group().equals(key) && x.score() >= 0;
    }
}
