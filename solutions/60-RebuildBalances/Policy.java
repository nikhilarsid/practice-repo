package s60;

import java.util.*;

final class Policy {
    static long apply(long balance, int delta) {
        return balance + delta < 0 ? balance : balance + delta;
    }
}
