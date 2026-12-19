package s28;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        data.slots.sort(Policy.order());
        int end = -1, count = 0;
        for (Slot s : data.slots) {
            if (s.start() >= end) {
                count++;
                end = s.end();
            }
        }
        return ""+count;
    }
}
