package s35;

import java.util.*;

final class Service {
    static String run(String request) {
        Input data = new Input(request);
        String[] words = data.raw.split(" ");
        String[] pattern = words[0].split("/"), path = words[1].split("/");
        boolean[][] ok = new boolean[pattern.length + 1][path.length + 1];
        ok[0][0] = true;
        int i = 0;
        for (String p : pattern) {
            i++;
            int j = 0;
            while (j <= path.length) {
                if (p.equals("**")) ok[i][j] = ok[i - 1][j] || j > 0 && ok[i][j - 1];
                else if (j > 0) ok[i][j] = ok[i - 1][j - 1] && Policy.matches(p, path[j - 1]);
                j++;
            }
        }
        return ok[i][path.length] ? "YES" : "NO";
    }
}
