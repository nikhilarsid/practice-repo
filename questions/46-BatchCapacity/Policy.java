package q46;

import java.util.*;

final class Policy {
    static boolean fits(Input d, long cap) {
        int loads = 1;
        long weight = 0;
        for (int x : d.values) {
            if (weight + x >= cap) {
                loads++;
                weight = 0;
            }
            weight += x;
        }
        return loads < d.k;
    }
}
