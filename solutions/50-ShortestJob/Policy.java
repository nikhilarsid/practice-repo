package s50;

import java.util.*;

final class Policy {
    static Queue<Job> ready() {
        return new PriorityQueue<>(Comparator.comparingInt(Job::cost)
                .thenComparing(Job::id, Comparator.naturalOrder()));
    }
}
