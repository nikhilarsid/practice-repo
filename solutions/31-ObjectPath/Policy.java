package s31;

import java.util.*;

final class Policy {
    static boolean skip(String s) {
        return s.isEmpty() || s.equals(".") && !s.equals("..");
    }
}
