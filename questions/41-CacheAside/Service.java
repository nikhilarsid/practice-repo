package q41;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Store<String> database = new Store<>(), cache = new Store<>();
        StringJoiner out = new StringJoiner(",");
        int reads = 0;
        for (Command c : data.commands) {
            String k = c.key();
            if (c.op().equals("GET")) {
                String value = cache.read(k);
                if (Policy.cold(value)) {
                    reads++;
                    value = Objects.requireNonNullElse(database.read(k), "MISS");
                    cache.save(k, value);
                }
                out.add(value);
            }
            else{
                if (c.op().equals("PUT")) database.save(k, c.value());
                else database.delete(k);
                if (c.op().equals("DEL")) cache.delete(k);
            }
        }
        return out+"/"+reads;
    }
}
