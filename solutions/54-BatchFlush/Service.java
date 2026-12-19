package s54;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        int total = 0;
        List<String> batch = new ArrayList<>();
        StringJoiner out = new StringJoiner(",");
        for (Job job : data.jobs) {
            if (!batch.isEmpty() && Policy.overflow(total, job, data.k)) {
                out.add(String.join("+", batch));
                batch.clear();
                total = 0;
            }
            batch.add(job.id());
            total += job.cost();
        }
        if (!batch.isEmpty()) out.add(String.join("+", batch));
        return out.toString();
    }
}
