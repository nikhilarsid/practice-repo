package q45;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        Collections.sort(data.values);
        int left = 0, right = data.values.size() - 1;
        long best = (long)data.values.get(0) + data.values.get(right);
        while (left <= right) {
            long sum = (long)data.values.get(left) + data.values.get(right);
            long diff = Policy.distance(sum, data.k), old = Policy.distance(best, data.k);
            if (diff < old || diff == old && sum > best) best = sum;
            if (sum < data.k) left++;
            else right--;
        }
        return ""+best;
    }
}
