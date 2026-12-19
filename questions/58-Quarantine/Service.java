package q58;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Map<Policy.Id, Integer> first = new HashMap<>();
        Set<Policy.Id> bad = new HashSet<>();
        for (Row r : data.rows) {
            var id = Policy.identify(r);
            Integer old = first.putIfAbsent(id, r.value());
            if (old != null && old != r.value()) bad.add(id);
            else bad.remove(id);
        }
        bad.forEach(first::remove);
        return first.values().stream().mapToLong(Integer::longValue).sum()+"/"+bad.size();
    }
}
