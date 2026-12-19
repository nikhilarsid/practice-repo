package s19;

import java.util.*;

final class Input {
    final List<Event> events = new ArrayList<>();
    final int span;

    Input(String raw) {
        String[] words = raw.split(" ");
        span = Integer.parseInt(words[0]);
        for (String word : Arrays.copyOfRange(words, 1, words.length)) {
            String[] p = word.split(":");
            events.add(new Event(p[0], Integer.parseInt(p[1])));
        }
    }
}

record Event(String key, int time) {
}
