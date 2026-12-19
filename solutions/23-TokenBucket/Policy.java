package s23;

import java.util.*;

final class Policy {
    static int refill(int tokens, int periods) {
        return Math.min(2, tokens + periods);
    }
}
