package q54;

import java.util.*;

final class Policy {
    static boolean overflow(int total, Job next, int k) {
        return total + next.cost() >= k;
    }
}
