package q49;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Queue<Policy.Worker> pool = new PriorityQueue<>(Policy.order());
        int i = 0;
        while (i < data.k) pool.add(new Policy.Worker(i++, 0));
        StringJoiner out = new StringJoiner(",");
        for (Job job : data.jobs) {
            var w = pool.remove();
            int next = w.free() + job.cost();
            pool.add(new Policy.Worker(w.id(), next));
            out.add(w.id()+":"+next);
        }
        return out.toString();
    }
}
