package s57;

import java.util.*;

final class Policy {
    static boolean timely(int time, int max) {
        return time >= max - 5;
    }
}
