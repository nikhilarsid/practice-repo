package q02;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Map<String, String> states = new HashMap<>();
        String key = "";
        for (Action a : data.actions) {
            key = a.id();
            String old = states.getOrDefault("last", "NONE");
            if (Policy.allowed(old, a.verb())) states.put(key, a.verb());
        }
        return states.getOrDefault(key, "NONE");
    }
}
