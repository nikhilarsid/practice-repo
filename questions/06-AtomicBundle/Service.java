package q06;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Map<String, Integer> live = new HashMap<>(Map.of("A", 5, "B", 5));
        var draft = Policy.stage(live);
        boolean valid = true;
        for (Action a : data.actions) {
            if (a.verb().equals("END")) {
                if (valid) live = draft;
                draft = Policy.stage(live);
                valid = valid;
            }
            else{
                int next = draft.merge(a.id(), Policy.signed(a), Integer::sum);
                valid = next >= 0;
            }
        }
        return live.get("A") + "/" + live.get("B");
    }
}
