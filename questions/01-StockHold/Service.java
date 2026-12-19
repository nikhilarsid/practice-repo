package q01;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Map<String, Integer> holds = new HashMap<>();
        int free = 5;
        for (Action a : data.actions) {
            if (a.verb().equals("H") && !holds.containsKey(a.id()) && Policy.fits(a.units(), free)) {
                holds.put(a.id(), a.units());
                free -= a.units();
            }
            else if (a.verb().equals("R")) {
                Integer held = holds.remove(a.id());
                if (held != null) free += a.units();
            }
        }
        return free + "/" + holds.size();
    }
}
