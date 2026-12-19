package s15;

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
        check("a z", "a,z");
        check("a z a>b", "a,b,z");
        check("b a b>a", "b,a");
        check("a b a>b b>a", "CYCLE");
        check("a c a>c a>c", "a,c");
        check("x x x>x", "CYCLE");
        System.out.println("15-BuildOrder  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
