package q28;

import java.util.*;

final class Policy {
    static Comparator<Slot> order() {
        return Comparator.comparingInt(Slot::length);
    }
}
