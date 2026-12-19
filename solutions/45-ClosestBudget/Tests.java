package s45;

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
        check("5 2 3", "5");
        check("4 2 8", "10");
        check("5 1 3 5", "4");
        check("0 -3 1 4", "1");
        check("-2000000000 100000000 900000000 1000000000", "1000000000");
        check("6 1 2 3", "5");
        System.out.println("45-ClosestBudget  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
