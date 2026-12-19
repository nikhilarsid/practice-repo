package s42;

import java.util.*;

final class Policy {
    static String id(Command c) {
        return c.key()+"/"+c.value();
    }
}
