package s56;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Map<String, Row> latest = new TreeMap<>();
        for (Row r : data.rows) {
            latest.merge(r.key(), r, Policy::newer);
        }
        StringJoiner out = new StringJoiner(",");
        latest.forEach((k, r) -> {
            if (r.value() != -1) out.add(k+":"+r.value());
        });
        return out.toString();
    }
}
