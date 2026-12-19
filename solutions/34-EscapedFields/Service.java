package s34;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        boolean pending = false;
        int size = 0;
        StringJoiner out = new StringJoiner(",");
        for (char c : data.raw.toCharArray()) {
            if (Policy.escape(c, pending)) {
                pending = true;
                continue;
            }
            if (c == ',' && !pending) {
                out.add(""+size);
                size = 0;
            }
            else size++;
            pending = false;
        }
        if (pending) size++;
        out.add(""+size);
        return out.toString();
    }
}
