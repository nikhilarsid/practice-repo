package s60;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Map<String, Map<Integer, Integer>> groups = new TreeMap<>();
        for (Row r : data.rows) {
            groups.computeIfAbsent(r.key(), k -> new TreeMap<>()).putIfAbsent(r.offset(), r.value());
        }
        StringJoiner out = new StringJoiner(",");
        groups.forEach((key, events) -> {
            long balance = 0;
            for (int value : events.values()) balance = Policy.apply(balance, value);
            out.add(key+":"+balance);
        });
        return out.toString();
    }
}
