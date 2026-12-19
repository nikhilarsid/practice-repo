package s25;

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
        check("1-4", "3");
        check("2-3 1-8", "7");
        check("1-8 2-3 4-9", "8");
        check("4-6 0-2", "4");
        check("1-3 3-4", "3");
        check("0-9 3-5 6-8", "9");
        System.out.println("25-OccupiedTime  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
