package s25;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Policy.order(data.slots);
        int total = 0, edge = 0;
        for (Slot s : data.slots) {
            total += Math.max(0, s.end() - Math.max(edge, s.start()));
            edge = Math.max(edge, s.end());
        }
        return ""+total;
    }
}
