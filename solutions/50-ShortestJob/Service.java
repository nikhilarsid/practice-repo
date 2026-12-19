package s50;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        var q = Policy.ready();
        int i = 0, now = 0;
        List<String> out = new ArrayList<>();
        while (out.size() < data.k && (i < data.jobs.size() || !q.isEmpty())) {
            if (q.isEmpty()) now = Math.max(now, data.jobs.get(i).arrival());
            while (i < data.jobs.size() && (q.isEmpty() || data.jobs.get(i).arrival() <= now)) q.add(data.jobs.get(i++));
            Job next = q.remove();
            now = next.finish(now);
            out.add(next.id());
        }
        return String.join(",", out);
    }
}
