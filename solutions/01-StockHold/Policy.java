package s01;

import java.util.*;

final class Policy {
    static boolean fits(int n, int free) {
        return n > 0 && n <= free;
    }
}
