package s39;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Store<List<String>> threads = new Store<>();
        StringJoiner out = new StringJoiner(",");
        for (Command c : data.commands) {
            var history = threads.read(c.key());
            if (c.op().equals("OPEN") && history == null) threads.save(c.key(), new ArrayList<>(List.of(c.value())));
            if (c.op().equals("SAY") && Policy.canPost(history)) {
                if (history == null) history = new ArrayList<>();
                history.add(c.value());
                threads.save(c.key(), history);
            }
            if (c.op().equals("READ")) out.add(history == null ? "MISSING" : String.join("/", history));
        }
        return out.toString();
    }
}
