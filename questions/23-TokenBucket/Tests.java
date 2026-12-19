package q23;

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
        check("5 a:0 b:0 c:0", "2");
        check("5 a:0 a:4 a:5", "3");
        check("2 a:8 b:8 c:8", "2");
        check("3 a:1 b:2 c:3 d:5 e:6", "4");
        check("1 a:0 a:1 a:1 a:1", "3");
        check("4", "0");
        System.out.println("23-TokenBucket  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
