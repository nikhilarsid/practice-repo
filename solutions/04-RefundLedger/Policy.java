package s04;

import java.util.*;

final class Policy {
    static boolean covered(int balance, int n) {
        return n > 0 && balance >= n;
    }
}
