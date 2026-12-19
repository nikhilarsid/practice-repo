package q33;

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
        check("1 1", "EQ");
        check("1.10 1.2", "GT");
        check("2 2.0.1", "LT");
        check("02.1 2.1", "EQ");
        check("3.1 3", "GT");
        check("1.0 1", "EQ");
        System.out.println("33-ReleaseCompare  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
