package q12;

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
        check("3 1 a:x:3", "a");
        check("3 2 a:x:5", "");
        check("0 1 a:x:-1 a:y:0", "");
        check("4 2 b:x:3 b:y:5 a:x:4 a:y:4", "a,b");
        check("2 0 a:x:1", "");
        check("1 0 b:x:2", "b");
        System.out.println("12-ReviewThreshold  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
