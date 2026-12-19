package s43;

import java.util.*;

final class Policy {
    static boolean expired(int index, int now, int width) {
        return index <= now - width;
    }
}
