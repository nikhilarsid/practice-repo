package s51;

import java.util.*;

final class Input {
    final List<Job> jobs = new ArrayList<>();
    final int k;

    Input(String raw) {
        String[] words = raw.split(" ");
        k = Integer.parseInt(words[0]);
        for (String token : Arrays.copyOfRange(words, 1, words.length)) {
            String[] p = token.split(":");
            jobs.add(new Job(p[0], Integer.parseInt(p[1]), Integer.parseInt(p[2])));
        }
    }
}

record Job(String id, int arrival, int cost) {

    int finish(int clock) {
        return Math.max(arrival, clock) + cost;
    }
}
