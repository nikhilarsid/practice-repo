package q59;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Set<Integer> offsets = new LinkedHashSet<>();
        for (Row r : data.rows) offsets.add(r.offset());
        StringJoiner out = new StringJoiner(",");
        int next = 0;
        for (int n : offsets) {
            if (next < n) out.add(Policy.range(next, n));
            next = n + 1;
        }
        return out.toString();
    }
}
