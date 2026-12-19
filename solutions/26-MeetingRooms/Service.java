package s26;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        PriorityQueue<Integer> ends = new PriorityQueue<>();
        int peak = 0;
        data.slots.sort(Comparator.comparingInt(Slot::start));
        for (Slot s : data.slots) {
            while (!ends.isEmpty() && Policy.free(ends.peek(), s.start())) ends.remove();
            ends.add(s.end());
            peak = Math.max(peak, ends.size());
        }
        return ""+peak;
    }
}
