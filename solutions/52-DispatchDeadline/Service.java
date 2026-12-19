package s52;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        int now = 0;
        StringJoiner out = new StringJoiner(",");
        for (Job j : data.jobs) {
            boolean ok = Policy.allowed(j, now, data.k);
            if (ok) out.add(j.id());
            if (ok) now = j.finish(now);
        }
        return out.toString();
    }
}
