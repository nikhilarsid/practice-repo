package q30;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        data.slots.sort(Comparator.comparingInt(Slot::end));
        int[] best = new int[data.slots.size() + 1];
        int i = 0;
        for (Slot slot : data.slots) {
            int j = Policy.compatible(data.slots, i);
            best[i + 1] = Math.max(best[j], best[j] + slot.length());
            i++;
        }
        return ""+best[i];
    }
}
