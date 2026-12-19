package s47;

import java.util.*;

final class Policy {
    static int rank(int percent, int n) {
        return Math.max(1, (percent * n + 99) / 100);
    }
}
