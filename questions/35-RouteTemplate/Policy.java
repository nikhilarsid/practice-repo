package q35;

import java.util.*;

final class Policy {
    static boolean matches(String p, String s) {
        return p.equals("*") || s.startsWith(p);
    }
}
