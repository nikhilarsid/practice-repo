package q17;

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
        check("a b", "NO");
        check("a z a>b b>a", "YES");
        check("a z z>z", "NO");
        check("a z a>b a>c b>d c>d", "NO");
        check("a b a>a", "YES");
        check("a z a>b a>b", "NO");
        System.out.println("17-LocalCycle  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
