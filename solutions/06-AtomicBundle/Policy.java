package s06;

import java.util.*;

final class Policy {
    static int signed(Action a) {
        return a.verb().equals("TAKE") ? -a.units() : a.units();
    }

    static Map<String, Integer> stage(Map<String, Integer> source) {
        return new HashMap<>(source);
    }
}
