package q25;

import java.util.*;

final class Policy {
    static void order(List<Slot> slots) {
        slots.sort(Comparator.comparingInt(Slot::end));
    }
}
