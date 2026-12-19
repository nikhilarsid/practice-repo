package s36;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Deque<String> open = new ArrayDeque<>();
        int peak = 0;
        for (String word : data.fields(" ")) {
            String name = word.substring(1);
            if (word.startsWith("+")) open.add(name);
            else if (!Policy.closes(open, name)) return "INVALID";
            peak = Math.max(peak, open.size());
        }
        return open.isEmpty() ? ""+peak : "INVALID";
    }
}
