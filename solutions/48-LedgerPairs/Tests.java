package s48;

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
        check("4 2", "0");
        check("4 2 2 2 2", "6");
        check("5 1 1 4 4", "4");
        check("0 -1 1", "1");
        check("3 2 2 4", "0");
        check("0 0 0 -1 1", "2");
        System.out.println("48-LedgerPairs  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
