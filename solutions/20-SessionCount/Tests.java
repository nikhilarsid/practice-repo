package s20;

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
        check("3 a:0 a:3", "1");
        check("3 a:0 a:2 a:4", "1");
        check("2 a:0 b:1 a:4 b:5", "4");
        check("3 a:0 a:4 a:5", "2");
        check("2", "0");
        System.out.println("20-SessionCount  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
