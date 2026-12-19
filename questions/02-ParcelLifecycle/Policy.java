package q02;

import java.util.*;

final class Policy {
    static boolean allowed(String old, String next) {
        return switch (next) {
            case "NEW" -> true;
            case "PACK" -> old.equals("NEW");
            case "SHIP" -> old.equals("PACK");
            case "DONE" -> old.equals("SHIP");
            case "CANCEL" -> !old.equals("DONE");
            default -> false;
        };
    }
}
