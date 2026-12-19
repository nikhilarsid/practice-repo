package q49;

import java.util.*;

final class Policy {
    record Worker(int id, int free) {
    }

    static Comparator<Worker> order() {
        return Comparator.comparingInt(Worker::free).thenComparingInt(w -> -w.id());
    }
}
