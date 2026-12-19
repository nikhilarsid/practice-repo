package s58;

import java.util.*;

final class Policy {
    record Id(String key, int offset) {
    }

    static Id identify(Row r) {
        return new Id(r.key(), r.offset());
    }
}
