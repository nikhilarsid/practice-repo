package q31;

public class Tests {
    private static int passed, attempted;

    private static void check(String request, String expected) {
        attempted++;
        try {
            String actual = Service.run(request);
            if (expected.equals(actual)) {
                passed++;
                return;
            }
            System.out.printf("FAIL [%s] expected <%s> got <%s>%n", request, expected, actual);
        } catch (RuntimeException ex) {
            System.out.println("ERROR [" + request + "] " + ex);
            ex.printStackTrace(System.out);
        }
    }

    public static void main(String[] args) {
        check("a/b", "/a/b");
        check("a/b/../c", "/a/c");
        check("/../../x", "/x");
        check("/.env/./a", "/.env/a");
        check("x//y/..", "/x");
        check(".../z", "/.../z");
        System.out.println("31-ObjectPath  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
