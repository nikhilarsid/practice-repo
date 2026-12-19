package q41;

import java.util.*;

final class Policy {
    static boolean cold(String value) {
        return value == null || value.equals("MISS");
    }
}
