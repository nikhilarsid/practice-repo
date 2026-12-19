package s25;

import java.util.*;

final class Input {
    final List<Slot> slots = new ArrayList<>();

    Input(String raw) {
        for (String token : raw.split(" ")) {
            String[] p = token.split("-");
            slots.add(new Slot(Integer.parseInt(p[0]), Integer.parseInt(p[1])));
        }
    }
}

record Slot(int start, int end) {

    int length() {
        return end - start;
    }
}
