package q03;

import java.util.*;

final class Policy {
    static int quantity(Action a, int old) {
        return switch (a.verb()) {
            case "ADD" -> a.units();
            case "SET" -> old + a.units();
            default -> 0;
        };
    }
}
