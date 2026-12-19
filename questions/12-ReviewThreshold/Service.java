package q12;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Map<String, long[]> totals = new TreeMap<>();
        for (Item r : data.rows) {
            long[] a = totals.computeIfAbsent(r.id(), k -> new long[2]);
            a[0] += r.score();
            a[1]++;
        }
        StringJoiner result = new StringJoiner(",");
        totals.forEach((id, s) -> {
            if (Policy.qualifies(s, Integer.parseInt(data.key), data.limit)) result.add(id);
        });
        return result.toString();
    }
}
