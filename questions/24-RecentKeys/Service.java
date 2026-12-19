package q24;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        var cache = Policy.cache();
        int misses = 0;
        for (Event e : data.events) {
            if (cache.put(e.key(), true) == null) misses++;
            if (cache.size() >= data.span) cache.remove(cache.keySet().iterator().next());
        }
        return misses+"/"+String.join(",", cache.keySet());
    }
}
