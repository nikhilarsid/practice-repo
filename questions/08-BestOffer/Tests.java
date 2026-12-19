package q08;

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
        check("x 2 a:x:4", "a:4");
        check("x 1 b:x:2 a:x:4", "a:4");
        check("x 2 a:x:0 a:x:9", "a:9");
        check("x 2 a:x:2 a:x:7", "a:2");
        check("x 1 a:y:2 b:x:-1", "");
        check("x 0 a:x:5", "");
        System.out.println("08-BestOffer  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
