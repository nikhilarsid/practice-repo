package s03;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Map<String, Integer> cart = new HashMap<>();
        for (Action a : data.actions) {
            int next = Math.min(9, Policy.quantity(a, cart.getOrDefault(a.id(), 0)));
            if (next == 0) cart.remove(a.id());
            else cart.put(a.id(), next);
        }
        return cart.size() + "/" + cart.values().stream().mapToInt(Integer::intValue).sum();
    }
}
