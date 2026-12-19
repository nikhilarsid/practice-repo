package q33;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        String[] versions = data.raw.split(" ");
        var left = new Input(versions[0]).fields(".");
        var right = new Input(versions[1]).fields(".");
        int i = 0;
        while (i < Math.min(left.size(), right.size())) {
            int cmp = Policy.compare(i < left.size() ? left.get(i) : "0", i < right.size() ? right.get(i) : "0");
            if (cmp != 0) return cmp < 0 ? "LT" : "GT";
            i++;
        }
        return "EQ";
    }
}
