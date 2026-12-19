package q10;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        var bands = Policy.bands();
        for (Item r : data.rows) {
            if (r.group().equals(data.key)) bands.computeIfAbsent(r.score(), k -> new ArrayList<>()).add(r.id());
        }
        return String.join(",", bands.values().stream().flatMap(List::stream).limit(data.limit).toList());
    }
}
