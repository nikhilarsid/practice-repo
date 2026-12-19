package s48;

import java.util.*;

final class Input {
    final int k;
    final List<Integer> values = new ArrayList<>();

    Input(String raw) {
        String[] words = raw.split(" ");
        k = Integer.parseInt(words[0]);
        for (String w : Arrays.copyOfRange(words, 1, words.length)) values.add(Integer.valueOf(w));
    }
}
