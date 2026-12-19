package s29;

import java.util.*;

final class Policy {
    static boolean ended(int end, Slot next) {
        return end <= next.start();
    }
}
