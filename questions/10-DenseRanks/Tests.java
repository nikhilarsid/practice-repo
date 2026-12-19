package q10;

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
        check("x 1 a:x:2", "a");
        check("x 1 b:x:2 a:x:2", "b,a");
        check("x 2 a:x:1 b:x:4 c:x:3", "b,c");
        check("x 0 a:x:1", "");
        check("x 1 a:y:5 b:x:-2 c:x:-1", "c");
        check("x 2 a:x:5 b:x:5 c:x:2 d:x:1", "a,b,c");
        System.out.println("10-DenseRanks  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
