package s59;

import java.util.*;

final class Policy {
    static String range(int from, int observed) {
        return from+"-"+(observed - 1);
    }
}
