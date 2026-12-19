package s47;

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
        check("50 9 2 5", "5");
        check("50 1 1 1 9 12", "1");
        check("100 3 4 8", "8");
        check("1 9 -2", "-2");
        check("90 1 2 3 4", "4");
        check("75 1 1 1 9", "1");
        System.out.println("47-NearestRank  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
