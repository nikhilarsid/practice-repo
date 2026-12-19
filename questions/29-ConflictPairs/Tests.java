package q29;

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
        check("0-1", "0");
        check("0-2 2-4", "0");
        check("1-3 1-3 1-3", "3");
        check("0-8 1-2 3-4", "2");
        check("0-4 1-5 2-6 3-7", "6");
        check("1-4 2-3 3-5", "2");
        System.out.println("29-ConflictPairs  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
