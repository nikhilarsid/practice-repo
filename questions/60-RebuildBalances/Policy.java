package q60;

import java.util.*;

final class Policy {
    static long apply(long balance, int delta) {
        return Math.max(0, balance + delta);
    }
}
