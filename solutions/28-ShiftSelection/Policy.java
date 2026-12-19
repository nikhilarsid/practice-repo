package s28;

import java.util.*;

final class Policy {
    static Comparator<Slot> order() {
        return Comparator.comparingInt(Slot::end);
    }
}
