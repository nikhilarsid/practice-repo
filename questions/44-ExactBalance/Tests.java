package q44;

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
        check("3 1 2", "1");
        check("0 0 0 0", "6");
        check("2 1 1 1", "2");
        check("4 1 1", "0");
        check("-1 -1 0 -1", "4");
        check("0 1000000000 1000000000 1000000000 -1000000000", "1");
        System.out.println("44-ExactBalance  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
