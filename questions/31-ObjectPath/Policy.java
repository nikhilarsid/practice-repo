package q31;

import java.util.*;

final class Policy {
    static boolean skip(String s) {
        return s.isEmpty() || s.startsWith(".") && !s.equals("..");
    }
}
