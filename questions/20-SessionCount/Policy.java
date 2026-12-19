package q20;

import java.util.*;

final class Policy {
    static boolean fresh(Integer last, int now, int span) {
        return last == null || now - last >= span;
    }
}
