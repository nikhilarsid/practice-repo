package q18;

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
        check("a a a>a", "1");
        check("a b a>b a>b", "1");
        check("a d a>b a>c b>d c>d", "2");
        check("a b a>b a>c c>b", "1");
        check("a c c>a", "0");
        check("a e a>b a>c b>d c>d d>e d>b", "2");
        System.out.println("18-ShortestRoutes  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
