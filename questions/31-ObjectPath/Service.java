package q31;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Deque<String> parts = new ArrayDeque<>();
        for (String s : data.fields("/")) {
            if (Policy.skip(s)) continue;
            if (s.equals("..")) {
                if (!parts.isEmpty()) parts.removeFirst();
            }
            else parts.add(s);
        }
        return "/"+String.join("/", parts);
    }
}
