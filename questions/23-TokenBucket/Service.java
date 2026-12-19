package q23;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        int tokens = 2, anchor = 0, accepted = 0;
        for (Event e : data.events) {
            int periods = (e.time() - anchor) / data.span;
            tokens = Policy.refill(tokens, periods);
            anchor = e.time();
            if (tokens > 0) {
                tokens--;
                accepted++;
            }
        }
        return ""+accepted;
    }
}
