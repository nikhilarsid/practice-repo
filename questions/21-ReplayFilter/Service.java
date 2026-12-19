package q21;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Map<String, Integer> sent = new HashMap<>();
        StringJoiner out = new StringJoiner(",");
        for (Event e : data.events) {
            boolean ok = Policy.ready(sent.get(e.key()), e, data.span);
            if (ok) out.add(e.key()+":"+e.time());
            sent.put(e.key(), e.time());
        }
        return out.toString();
    }
}
