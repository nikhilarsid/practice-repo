package s56;

import java.util.*;

final class Policy {
    static Row newer(Row old, Row next) {
        return next.offset() >= old.offset() ? next : old;
    }
}
