package q30;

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
        check("0-4", "4");
        check("0-4 4-8", "8");
        check("0-6 5-7", "6");
        check("0-9 1-2 3-5", "9");
        check("0-3 3-7 6-8", "7");
        check("0-2 1-5 5-8 8-9", "8");
        System.out.println("30-MaxPaidHours  " + passed + "/" + attempted);
        if (passed != attempted) throw new AssertionError("Unresolved cases");
    }
}
