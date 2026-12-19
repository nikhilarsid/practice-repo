package s04;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Map<String, Integer> funds = new HashMap<>();
        int count = 0;
        for (Action a : data.actions) {
            int n = a.units();
            if (a.verb().equals("PAY")) {
                if (n > 0) funds.putIfAbsent(a.id(), n);
            }
            else{
                int left = funds.getOrDefault(a.id(), 0);
                if (Policy.covered(left, n)) {
                    funds.put(a.id(), left - n);
                    count++;
                }
            }
        }
        return funds.values().stream().mapToInt(Integer::intValue).sum() + "/" + count;
    }
}
