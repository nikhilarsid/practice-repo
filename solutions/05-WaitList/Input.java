package s05;

import java.util.*;

final class Input {
    final List<Action> actions = new ArrayList<>();

    Input(String raw) {
        for (String word : raw.split(" ")) {
            String[] p = word.split(":");
            actions.add(new Action(p[0], p[1], Integer.parseInt(p[2])));
        }
    }
}

record Action(String verb, String id, int units) {
}
