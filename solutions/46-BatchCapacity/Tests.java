package s46;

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
        check("1 2 3", "5");
        check("2 2 3", "3");
        check("2 1 2 3 4", "6");
        check("3 2 2 2", "2");
        check("2 1000000000 1000000000 1000000000", "2000000000");
        check("1 1000000000 1000000000 1000000000", "3000000000");
        System.out.println("46-BatchCapacity  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
