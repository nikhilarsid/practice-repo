package s05;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Map<String, Integer> queue = new LinkedHashMap<>();
        StringJoiner result = new StringJoiner(",");
        for (Action a : data.actions) {
            int seats = a.units();
            if (a.verb().equals("JOIN") && Policy.valid(seats)) queue.putIfAbsent(a.id(), seats);
            if (a.verb().equals("EXIT")) queue.remove(a.id());
            if (a.verb().equals("SEAT")) {
                var it = queue.entrySet().iterator();
                while (it.hasNext()) {
                    var group = it.next();
                    if (group.getValue() > seats) break;
                    seats -= group.getValue();
                    result.add(group.getKey());
                    it.remove();
                }
            }
        }
        return result.toString();
    }
}
