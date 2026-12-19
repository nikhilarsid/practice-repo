package s46;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        long low = Collections.max(data.values), high = data.values.stream()
                .mapToLong(Integer::longValue).sum();
        while (low < high) {
            long mid = low + (high - low) / 2;
            if (Policy.fits(data, mid)) high = mid;
            else low = mid + 1;
        }
        return ""+low;
    }
}
