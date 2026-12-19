package q37;

import java.util.*;

final class Policy {
    static String id(Command c) {
        return c.key().split("/")[1];
    }
}
