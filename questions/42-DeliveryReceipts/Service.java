package q42;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Store<Boolean> pending = new Store<>();
        Set<String> done = new HashSet<>();
        for (Command c : data.commands) {
            String id = Policy.id(c);
            if (c.op().equals("SEND")) {
                pending.save(id, true);
            }
            else if (!done.contains(id)) {
                pending.delete(id);
                done.add(id);
            }
        }
        return pending.size()+"/"+done.size();
    }
}
