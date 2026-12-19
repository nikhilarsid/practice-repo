package s43;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Deque<Integer> q = new ArrayDeque<>();
        StringJoiner out = new StringJoiner(",");
        int i = 0;
        for (int n : data.values) {
            while (!q.isEmpty() && Policy.expired(q.peek(), i, data.k)) q.remove();
            while (!q.isEmpty() && data.values.get(q.getLast()) <= n) q.removeLast();
            q.add(i);
            if (i >= data.k - 1) out.add(""+data.values.get(q.peek()));
            i++;
        }
        return out.toString();
    }
}
