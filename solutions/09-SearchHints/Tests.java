package s09;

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
        check("a 1 Apple:x:1", "apple");
        check("A 2 art:x:2", "art");
        check("ab 2 cab:x:0 ab:x:2", "ab");
        check("a 2 A:x:1 a:y:2 AX:x:3", "a,ax");
        check("x 3 zoo:x:1", "");
        check("b 0 B:x:3", "");
        System.out.println("09-SearchHints  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
