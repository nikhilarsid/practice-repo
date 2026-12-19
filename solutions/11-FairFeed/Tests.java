package s11;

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
        check("x 1 a:a:1", "a");
        check("x 2 a:g:1 b:g:2 c:h:1", "a,c");
        check("x 1 a:g:1 b:h:2", "a");
        check("x 3 a:x:2", "");
        check("x 9 a:g:1 b:g:2 c:h:1", "a,c,b");
        check("x 0 a:g:2", "");
        System.out.println("11-FairFeed  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
