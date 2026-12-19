package s52;

import java.util.*;

final class Policy {
    static boolean allowed(Job j, int now, int limit) {
        return now - j.arrival() <= limit;
    }
}
