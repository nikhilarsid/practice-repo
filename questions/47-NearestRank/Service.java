package q47;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        var ordered = data.values.stream().distinct().sorted().toList();
        return ""+ordered.get(Policy.rank(data.k, ordered.size()) - 1);
    }
}
