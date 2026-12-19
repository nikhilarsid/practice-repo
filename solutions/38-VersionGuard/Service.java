package s38;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Store<Integer> versions = new Store<>();
        StringJoiner result = new StringJoiner(",");
        for (Command c : data.commands) {
            int v = Objects.requireNonNullElse(versions.read(c.key()), 0);
            if (c.op().equals("GET")) result.add(""+v);
            else{
                boolean ok = Policy.accept(v, Integer.parseInt(c.value()));
                result.add(ok ? "OK" : "STALE");
                if (ok) versions.save(c.key(), v + 1);
            }
        }
        return result.toString();
    }
}
