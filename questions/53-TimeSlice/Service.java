package q53;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Deque<Job> q = new ArrayDeque<>(data.jobs);
        StringJoiner out = new StringJoiner(",");
        while (!q.isEmpty()) {
            Job j = q.remove();
            int left = j.cost() - data.k;
            if (Policy.finished(left)) out.add(j.id());
            else q.addFirst(new Job(j.id(), 0, Math.max(0, left)));
        }
        return out.toString();
    }
}
