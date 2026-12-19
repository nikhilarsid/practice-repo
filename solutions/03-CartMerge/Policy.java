package s03;

import java.util.*;

final class Policy {
    static int quantity(Action a, int old) {
        return switch (a.verb()) {
            case "ADD" -> old + a.units();
            case "SET" -> a.units();
            default -> 0;
        };
    }
}
