package s30;

import java.util.*;

final class Policy {
    static int compatible(List<Slot> rows, int i) {
        int lo = 0, hi = i;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (rows.get(mid).end() <= rows.get(i).start()) lo = mid + 1;
            else hi = mid;
        }
        return lo;
    }
}
