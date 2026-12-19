package q29;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        data.slots.sort(Comparator.comparingInt(Slot::start));
        Queue<Integer> ends = new PriorityQueue<>();
        long conflicts = 0;
        for (Slot s : data.slots) {
            while (!ends.isEmpty() && Policy.ended(ends.peek(), s)) ends.remove();
            conflicts += Math.min(1, ends.size());
            ends.add(s.end());
        }
        return ""+conflicts;
    }
}
