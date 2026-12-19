package q31;

import java.util.*;

final class Input {
    final String raw;

    Input(String request) {
        raw = request;
    }

    List<String> fields(String delimiter) {
        return Arrays.asList(raw.split(java.util.regex.Pattern.quote(delimiter), -1));
    }
}
