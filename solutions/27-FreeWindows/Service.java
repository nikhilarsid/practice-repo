package s27;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Slot day = data.slots.remove(0);
        int cursor = day.start();
        data.slots.sort(Comparator.comparingInt(Slot::start));
        StringJoiner out = new StringJoiner(",");
        for (Slot s : data.slots) {
            if (s.end() <= day.start()) continue;
            int stop = Math.min(day.end(), s.start());
            if (cursor < stop) out.add(cursor+"-"+stop);
            cursor = Policy.advance(cursor, s);
        }
        if (cursor < day.end()) out.add(cursor+"-"+day.end());
        return out.toString();
    }
}
