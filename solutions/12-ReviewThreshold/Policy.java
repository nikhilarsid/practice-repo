package s12;

import java.util.*;

final class Policy {
    static boolean qualifies(long[] stats, int floor, int size) {
        return stats[1] >= size && stats[0] >= floor * stats[1];
    }
}
