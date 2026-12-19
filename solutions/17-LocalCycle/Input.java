package s17;

import java.util.*;

final class Input {
    final String start, end;
    final Map<String, List<String>> graph = new TreeMap<>();

    Input(String raw) {
        String[] tokens = raw.split(" ");
        start = tokens[0];
        end = tokens[1];
        graph.put(start, new ArrayList<>());
        graph.put(end, new ArrayList<>());
        for (String edge : Arrays.copyOfRange(tokens, 2, tokens.length)) {
            String[] e = edge.split(">");
            graph.computeIfAbsent(e[0], k -> new ArrayList<>()).add(e[1]);
            graph.computeIfAbsent(e[1], k -> new ArrayList<>());
        }
    }
}
