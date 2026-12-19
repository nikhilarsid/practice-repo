package q32;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Map<String, String> sorted = new TreeMap<>();
        for (String pair : data.fields("&")) {
            int p = Policy.boundary(pair);
            if (p <= 0) continue;
            sorted.putIfAbsent(pair.substring(0, p).toLowerCase(Locale.ROOT), pair.substring(p + 1));
        }
        StringJoiner out = new StringJoiner("&");
        sorted.forEach((k, v) -> out.add(k+":"+v));
        return out.toString();
    }
}
