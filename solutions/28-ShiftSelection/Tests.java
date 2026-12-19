package s28;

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
        check("0-2", "1");
        check("0-2 2-5", "2");
        check("0-4 3-5 4-8", "2");
        check("1-7 2-3 4-5", "2");
        check("1-2 1-2", "1");
        check("8-9 2-8 0-2", "3");
        System.out.println("28-ShiftSelection  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
