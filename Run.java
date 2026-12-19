import java.nio.file.*;
import java.util.*;
import javax.tools.ToolProvider;

class Run {
    public static void main(String[] args) throws Exception {
        if (args.length < 1 || args.length > 2 || args.length == 2 && !args[1].equals("solution"))
            throw new IllegalArgumentException("java Run.java <number|all> [solution]");
        boolean answer = args.length == 2;
        var root = Path.of(answer ? "solutions" : "questions");
        String id = args[0].equals("all") ? "" : "%02d-".formatted(Integer.parseInt(args[0]));
        List<Path> dirs;
        try (var children = Files.list(root)) {
            dirs = children.filter(Files::isDirectory)
                .filter(p -> p.getFileName().toString().startsWith(id)).sorted().toList();
        }
        if (dirs.isEmpty()) throw new IllegalArgumentException("Unknown ticket");
        Path build = Files.createTempDirectory("java-practice");
        int failed = 0;
        try {
            var files = new ArrayList<>(List.of("-d", build.toString()));
            for (var dir : dirs) {
                try (var paths = Files.list(dir)) {
                    paths.filter(p -> p.toString().endsWith(".java")).forEach(p -> files.add(p.toString()));
                }
            }
            if (ToolProvider.getSystemJavaCompiler().run(null, null, null, files.toArray(String[]::new)) != 0)
                throw new IllegalStateException("Compilation failed");
            for (var dir : dirs) {
                String prefix = answer ? "s" : "q";
                String name = prefix + dir.getFileName().toString().substring(0, 2) + ".Tests";
                var process = new ProcessBuilder(Path.of(System.getProperty("java.home"), "bin", "java").toString(),
                    "-cp", build.toString(), name).inheritIO().start();
                if (!process.waitFor(10, java.util.concurrent.TimeUnit.SECONDS)) {
                    process.destroyForcibly().waitFor();
                    System.err.println(name + " timed out");
                    failed++;
                } else if (process.exitValue() != 0) failed++;
            }
        } finally {
            try (var paths = Files.walk(build)) {
                for (Path p : paths.sorted(Comparator.reverseOrder()).toList()) Files.deleteIfExists(p);
            }
        }
        if (failed > 0) System.exit(1);
    }
}
