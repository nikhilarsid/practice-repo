package s51;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Deque<Integer> finishes = new ArrayDeque<>();
        StringJoiner out = new StringJoiner(",");
        for (Job job : data.jobs) {
            Policy.release(finishes, job.arrival());
            if (finishes.size() == data.k) out.add(job.id());
            else finishes.add(job.finish(finishes.isEmpty() ? 0 : finishes.getLast()));
        }
        return out.toString();
    }
}
