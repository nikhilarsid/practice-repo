package s42;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Store<Boolean> pending = new Store<>();
        Set<String> done = new HashSet<>();
        for (Command c : data.commands) {
            String id = Policy.id(c);
            if (c.op().equals("SEND")) {
                if (!done.contains(id)) pending.save(id, true);
            }
            else if (pending.read(id) != null) {
                pending.delete(id);
                done.add(id);
            }
        }
        return pending.size()+"/"+done.size();
    }
}
