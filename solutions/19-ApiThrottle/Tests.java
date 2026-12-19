package s19;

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
        check("5 a:0 a:1 a:2", "YYN");
        check("5 a:0 a:1 a:5", "YYY");
        check("5 a:0 a:0 b:0", "YYY");
        check("5 a:0 a:1 a:2 a:5", "YYNY");
        check("1 a:0 a:0 a:0 a:1 a:1", "YYNYY");
        check("3", "");
        System.out.println("19-ApiThrottle  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
