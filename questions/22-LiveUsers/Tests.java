package q22;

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
        check("3 a:0", "1");
        check("3 a:0 b:3", "1,2");
        check("3 a:0 a:2 b:4", "1,1,2");
        check("1 x:0 y:0 z:2", "1,2,1");
        check("2 a:1 b:2 a:3 c:4", "1,2,2,3");
        check("2", "");
        System.out.println("22-LiveUsers  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
